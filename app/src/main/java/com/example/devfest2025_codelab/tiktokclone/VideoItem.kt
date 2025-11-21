package com.example.devfest2025_codelab.tiktokclone

import android.view.ViewGroup
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import com.example.devfest2025_codelab.R
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.delay
import kotlinx.coroutines.withTimeout

enum class VideoState {
    LOADING,
    READY,
    BUFFERING,
    ERROR
}

// Setiap state punya responsibility berbeda:
// - videoState: track player state (loading/ready/buffering/error)
// - isPaused: track play/pause state
// - showPlayPauseAnimation: control animation visibility
// - lastAction: determine icon untuk animation feedback
// - wasLongPress: distinguish long press vs tap
// - isFastForwarding: track fast forward state

@Composable
fun VideoItem(modifier: Modifier = Modifier, player: ExoPlayer, isVisible: Boolean) {
    // remember memastikan state survive recomposition
    var videoState by remember { mutableStateOf(VideoState.LOADING) }
    var isPaused by remember { mutableStateOf(false) }
    var showPlayPauseAnimation by remember { mutableStateOf(false) }
    var lastAction by remember { mutableStateOf<PlayPauseAction?>(null) }
    var wasLongPress by remember { mutableStateOf(false) }
    var isFastForwarding by remember { mutableStateOf(false) }

    // Key: player - effect restart ketika player instance berubah
    // Pattern: Listen external state changes dan update local state
    LaunchedEffect(player) {
        videoState = when (player.playbackState) {
            Player.STATE_BUFFERING -> VideoState.BUFFERING
            Player.STATE_READY -> VideoState.READY
            Player.STATE_ENDED -> VideoState.READY
            Player.STATE_IDLE -> VideoState.LOADING
            else -> VideoState.LOADING
        }
        val listener = object : Player.Listener {
            override fun onPlaybackStateChanged(playbackState: Int) {
                videoState = when (playbackState) {
                    Player.STATE_BUFFERING -> VideoState.BUFFERING
                    Player.STATE_READY -> VideoState.READY
                    Player.STATE_ENDED -> VideoState.READY
                    Player.STATE_IDLE -> VideoState.LOADING

                    else -> VideoState.LOADING
                }
            }

            override fun onIsPlayingChanged(isPlaying: Boolean) {
                // Only update isPaused when video is ready
                if (videoState == VideoState.READY) {
                    isPaused = !isPlaying
                }
            }

            override fun onPlayerError(error: androidx.media3.common.PlaybackException) {
                videoState = VideoState.ERROR
            }
        }
        player.addListener(listener)
    }

    // Pattern: React to external state changes (isVisible) dan control player
    LaunchedEffect(isVisible) {
        if (isVisible) {
            player.playWhenReady = true
            player.play()
            isPaused = false
        } else {
            player.pause()
            player.playWhenReady = false
        }
    }

    // Dipanggil saat composable leave composition
    DisposableEffect(player) {
        onDispose {
            player.pause()
        }
    }

    BoxWithConstraints(Modifier.fillMaxSize()) {
        val screenWidth = maxWidth
        // Video player
        AndroidView(
            factory = { ctx ->
                PlayerView(ctx).apply {
                    useController = false
                    layoutParams = ViewGroup.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.MATCH_PARENT
                    )
                    this.player = player
                }
            },
            update = { view ->
                if (view.player != player) {
                    view.player = player
                }
            },
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black)
        )

        // Full-screen clickable overlay
        // Multiple gesture handlers: onTap dan onPress
        Box(
            modifier = Modifier
                .fillMaxSize()
                .pointerInput(player, screenWidth) {
                    detectTapGestures(
                        onTap = {
                            if (wasLongPress) {
                                wasLongPress = false
                            } else {
                                if (videoState == VideoState.READY) {
                                    // TODO 18: Event handler update multiple states atomically
                                    // Pattern: Single event triggers multiple state changes
                                    if (player.isPlaying) {
                                        player.pause()
                                        lastAction = PlayPauseAction.PAUSE
                                    } else {
                                        player.play()
                                        lastAction = PlayPauseAction.PLAY
                                    }
                                    showPlayPauseAnimation = true
                                }
                            }
                        },
                        onPress = { offset ->
                            if (offset.x > screenWidth.value / 2f) {
                                try {
                                    // Tunggu long press
                                    withTimeout(viewConfiguration.longPressTimeoutMillis) {
                                        awaitRelease() // Tunggu jari diangkat
                                    }
                                } catch (e: TimeoutCancellationException) {
                                    // TODO 19: Long press event - enable fast forward state
                                    isFastForwarding = true
                                    wasLongPress = true
                                    player.setPlaybackSpeed(2.0f)
                                    awaitRelease()
                                    player.setPlaybackSpeed(1.0f)
                                    isFastForwarding = false
                                }
                            } else {
                                try {
                                    awaitRelease()
                                } catch (e: TimeoutCancellationException) {
                                    awaitRelease()
                                }
                            }
                        },
                    )
                }
        )

        // AnimatedVisibility react to isFastForwarding state
        AnimatedVisibility(
            visible = isFastForwarding,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 90.dp),
            enter = fadeIn(tween(100)),
            exit = fadeOut(tween(100))
        ) {
            Text(
                text = "Speed: 2x",
                color = Color.White,
                fontSize = 14.sp,
                modifier = Modifier
                    .background(Color.Black.copy(alpha = 0.5f), CircleShape)
                    .padding(horizontal = 12.dp, vertical = 6.dp)
            )
        }

        // Pause icon muncul hanya jika: isPaused && ready && !showing animation
        AnimatedVisibility(
            visible = isPaused && videoState == VideoState.READY && !showPlayPauseAnimation,
            enter = fadeIn(tween(300)),
            exit = fadeOut(tween(200)),
            modifier = Modifier.align(Alignment.Center)
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_pause),
                contentDescription = "Paused",
                tint = Color.White.copy(alpha = 0.6f),
                modifier = Modifier.size(48.dp)
            )
        }

        // LaunchedEffect inside AnimatedVisibility untuk auto-hide animation
        AnimatedVisibility(
            visible = showPlayPauseAnimation,
            enter = fadeIn(tween(150)) + scaleIn(
                tween(150),
                initialScale = 0.7f
            ),
            exit = fadeOut(tween(150)) + scaleOut(
                tween(150),
                targetScale = 1.3f
            ),
            modifier = Modifier.align(Alignment.Center)
        ) {
            LaunchedEffect(Unit) {
                delay(400) // Show for 400ms
                showPlayPauseAnimation = false
            }

            Box(
                modifier = Modifier
                    .size(100.dp)
                    .background(
                        Color.Black.copy(alpha = 0.6f),
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(
                        id = when (lastAction) {
                            PlayPauseAction.PLAY -> R.drawable.ic_play
                            PlayPauseAction.PAUSE -> R.drawable.ic_pause
                            null -> R.drawable.ic_pause
                        }
                    ),
                    contentDescription = when (lastAction) {
                        PlayPauseAction.PLAY -> "Playing"
                        PlayPauseAction.PAUSE -> "Paused"
                        null -> null
                    },
                    tint = Color.White,
                    modifier = Modifier.size(48.dp)
                )
            }
        }

        AnimatedVisibility(
            visible = videoState == VideoState.LOADING || videoState == VideoState.BUFFERING,
            enter = fadeIn(),
            exit = fadeOut(),
            modifier = Modifier.fillMaxSize()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.3f)),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(
                    color = Color.White
                )
            }
        }

        AnimatedVisibility(
            visible = videoState == VideoState.ERROR,
            enter = fadeIn(),
            exit = fadeOut(),
            modifier = Modifier.fillMaxSize()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black),
                contentAlignment = Alignment.Center
            ) {
                androidx.compose.material3.Text(
                    text = "Failed to load video",
                    color = Color.White
                )
            }
        }
    }
}

private enum class PlayPauseAction {
    PLAY,
    PAUSE
}
