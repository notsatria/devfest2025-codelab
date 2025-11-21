package com.example.devfest2025_codelab.tiktokclone

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.VerticalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlin.math.abs

private fun getSampleVideos() = listOf(
    "https://firebasestorage.googleapis.com/v0/b/notsatria-research.firebasestorage.app/o/uploads%2FTikTok%20Video%20from%20jenisikucing.mp4?alt=media&token=75109fab-76ad-4a5e-b15f-760fb0488a2e",
    "https://firebasestorage.googleapis.com/v0/b/notsatria-research.firebasestorage.app/o/uploads%2FTikTok%20Video%20from%20hewanpunyadunia.mp4?alt=media&token=5b0cd706-941f-4f2d-b101-4bfcc2dc06a8",
    "https://firebasestorage.googleapis.com/v0/b/notsatria-research.firebasestorage.app/o/uploads%2FTikTok%20Video%20from%20Goofy%20Gibber.mp4?alt=media&token=ea31cdf6-b6e4-4a4f-9e86-b733a7107837",
    "https://firebasestorage.googleapis.com/v0/b/notsatria-research.firebasestorage.app/o/uploads%2F2025-10-11%2023-28-57.mp4?alt=media&token=20a04e9b-3d20-4e8b-89de-ea589f591b03",
    "https://firebasestorage.googleapis.com/v0/b/notsatria-research.firebasestorage.app/o/uploads%2F2025-10-13%2021-44-49.mp4?alt=media&token=f9998936-6d57-4d5b-ab4d-71f98335f6c8",
    "https://firebasestorage.googleapis.com/v0/b/notsatria-research.firebasestorage.app/o/uploads%2F2025-10-02%2021-50-43.mp4?alt=media&token=a8191a39-4a8f-4894-9538-7b7584f14536",
    "https://firebasestorage.googleapis.com/v0/b/notsatria-research.firebasestorage.app/o/uploads%2F2025-07-27%2021-10-39.mp4?alt=media&token=d991dea3-8444-40da-9992-cc9d0a18d461",
    "https://firebasestorage.googleapis.com/v0/b/notsatria-research.firebasestorage.app/o/uploads%2F2025-07-24%2020-06-37.mp4?alt=media&token=6e698fae-561b-40c4-9099-64a7f529ce02"
)

// Pattern: Top-level composable manages resources dan hoist state down
@Composable
fun FeedRoute(modifier: Modifier = Modifier) {
    val playerManager = VideoPlayerManager(LocalContext.current)

    DisposableEffect(Unit) {
        onDispose {
            playerManager.release()
        }
    }

    FeedScreen(modifier, videoUrls = getSampleVideos(), playerManager = playerManager)
}

// Stateful composable yang hold state dan pass ke children
@Composable
fun FeedScreen(
    modifier: Modifier = Modifier,
    videoUrls: List<String> = emptyList(),
    playerManager: VideoPlayerManager
) {
    val pagerState = rememberPagerState {
        videoUrls.size
    }

    // Pattern: React to state changes dan trigger side effects
    LaunchedEffect(pagerState) {
        snapshotFlow { pagerState.currentPage }
            .distinctUntilChanged()
            .collect { page ->
                val nextIndex = page + 1
                if (nextIndex < videoUrls.size) {
                    playerManager.preloadVideo(videoUrls[nextIndex])
                }

                val nextUrl = if (nextIndex < videoUrls.size) videoUrls[nextIndex] else null
                playerManager.trimCache(videoUrls[page], nextUrl)
            }
    }

    Box(modifier.fillMaxSize()) {
        VideoVerticalPager(
            modifier = Modifier.fillMaxSize(),
            state = pagerState,
            videoUrls = videoUrls,
            playerManager = playerManager
        )
    }
}

// Pattern: Reusable component yang tidak manage state sendiri
@Composable
fun VideoVerticalPager(
    modifier: Modifier = Modifier,
    state: PagerState,
    videoUrls: List<String>,
    playerManager: VideoPlayerManager
) {
    VerticalPager(state, modifier = modifier) { page ->
        val url = videoUrls[page]
        // isVisible derived dari currentPage state
        val isVisible = state.currentPage == page
        val player = playerManager.getOrCreatePlayer(url)

        // Cleanup player yang jauh dari current position
        DisposableEffect(page) {
            onDispose {
                // Release players that are far from current position
                val distance = abs(state.currentPage - page)
                if (distance > 2) {
                    playerManager.releasePlayer(url)
                }
            }
        }

        Box(Modifier.fillMaxSize()) {
            VideoItem(
                modifier = Modifier.fillMaxSize(),
                player = player,
                isVisible = isVisible
            )
        }
    }
}
