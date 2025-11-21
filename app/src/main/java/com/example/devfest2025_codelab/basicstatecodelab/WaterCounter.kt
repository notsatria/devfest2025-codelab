package com.example.devfest2025_codelab.basicstatecodelab

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// [Composing State]
// TODO 1: Buatlah WaterCounter yang dapat menyimpan state jumlah gelas air yang diminum
// Uncomment kode di bawah ini untuk melihat hasilnya
//@Composable
//fun WaterCounter(modifier: Modifier = Modifier) {
//    val count = 0
//    Text(
//        text = "You've had $count glasses.",
//        modifier = modifier.padding(16.dp)
//    )
//}

// [Composing State]
// TODO 4: Tambahkan event pada Button untuk menambah jumlah gelas air yang diminum
// Uncomment kode di bawah ini dan comment kode di atas untuk melihat hasilnya
//@Composable
//fun WaterCounter(modifier: Modifier = Modifier) {
//    Column(modifier = modifier.padding(16.dp)) {
//        var count = 0
//        Text("You've had $count glasses.")
//        Button(onClick = { count++ }, Modifier.padding(top = 8.dp)) {
//            Text("Add one")
//        }
//    }
//}

// [Composing State]
// TODO 5: Buat state menjadi reactive
// Uncomment kode di bawah ini dan comment kode di atas untuk melihat hasilnya
//@Composable
//fun WaterCounter(modifier: Modifier = Modifier) {
//    Column(modifier = modifier.padding(16.dp)) {
//        // Changes to count are now tracked by Compose
//        val count: MutableState<Int> = mutableStateOf(0)
//
//        Text("You've had ${count.value} glasses.")
//        Button(onClick = { count.value++ }, Modifier.padding(top = 8.dp)) {
//            Text("Add one")
//        }
//    }
//}

// [Composing State]
// TODO 6: Gunakan remember untuk menyimpan state agar tidak hilang saat recomposition
// Uncomment kode di bawah ini dan comment kode di atas untuk melihat hasilnya
//@Composable
//fun WaterCounter(modifier: Modifier = Modifier) {
//    Column(modifier = modifier.padding(16.dp)) {
//        val count: MutableState<Int> = remember { mutableStateOf(0) }
//        Text("You've had ${count.value} glasses.")
//        Button(onClick = { count.value++ }, Modifier.padding(top = 8.dp)) {
//            Text("Add one")
//        }
//    }
//}

// TODO 6.5: Gunakan delegated property untuk menyederhanakan akses state
// Uncomment kode di bawah ini dan comment kode di atas untuk melihat hasilnya
//@Composable
//fun WaterCounter(modifier: Modifier = Modifier) {
//    Column(modifier = modifier.padding(16.dp)) {
//        var count: MutableState<Int> by remember { mutableStateOf(0) }
//        Text("You've had ${count.value} glasses.")
//        Button(onClick = { count.value++ }, Modifier.padding(top = 8.dp)) {
//            Text("Add one")
//        }
//    }
//}

// [Composing State]
// TODO 7: Membuat state driven UI dengan conditional
// Uncomment kode di bawah ini dan comment kode di atas untuk melihat hasilnya
//@Composable
//fun WaterCounter(modifier: Modifier = Modifier) {
//    Column(modifier = modifier.padding(16.dp)) {
//        var count by remember { mutableStateOf(0) }
//
//        if (count > 0) {
//            // This text is present if the button has been clicked
//            // at least once; absent otherwise
//            Text("You've had $count glasses.")
//        }
//        Button(onClick = { count++ }, Modifier.padding(top = 8.dp)) {
//            Text("Add one")
//        }
//    }
//}

// [Composing State]
// TODO 9: Tambahkan WellnessTaskItem ke dalam WaterCounter saat count > 0 & Tambahkan tombol untuk mereset count
// Uncomment kode di bawah ini dan comment kode di atas untuk melihat hasilnya
//@Composable
//fun WaterCounter(modifier: Modifier = Modifier) {
//    Column(modifier = modifier.padding(16.dp)) {
//        var count by remember { mutableStateOf(0) }
//        if (count > 0) {
//            var showTask by remember { mutableStateOf(true) }
//            if (showTask) {
//                WellnessTaskItem(
//                    onClose = { showTask = false },
//                    taskName = "Have you taken your 15 minute walk today?"
//                )
//            }
//            Text("You've had $count glasses.")
//        }
//
//        Row(Modifier.padding(top = 8.dp)) {
//            Button(onClick = { count++ }, enabled = count < 10) {
//                Text("Add one")
//            }
//            Button(
//                onClick = { count = 0 },
//                Modifier.padding(start = 8.dp)) {
//                Text("Clear water count")
//            }
//        }
//    }
//}

// [State Persistence]
// TODO 10: Kembalikan WaterCounter ke bentuk semula, coba rotate layar dan lihat apa yang terjadi
// Setelah itu, ubah remember menjadi rememberSaveable pada count dan showTask
// Uncomment kode di bawah ini dan comment kode di atas untuk melihat hasilnya
//@Composable
//fun WaterCounter(modifier: Modifier = Modifier) {
//    Column(modifier = modifier.padding(16.dp)) {
//        var count by remember { mutableStateOf(0) }
//        if (count > 0) {
//            Text("You've had $count glasses.")
//        }
//        Button(onClick = { count++ }, Modifier.padding(top = 8.dp), enabled = count < 10) {
//            Text("Add one")
//        }
//    }
//}

// [State Hoisting]
// TODO 11: Buat WaterCounter menjadi stateless dengan mengangkat state ke atas
// Uncomment kode di bawah ini dan comment kode di atas untuk melihat hasilnya
//@Composable
//fun StatelessCounter(count: Int, onIncrement: () -> Unit, modifier: Modifier = Modifier) {
//    Column(modifier = modifier.padding(16.dp)) {
//        if (count > 0) {
//            Text("You've had $count glasses.")
//        }
//        Button(onClick = onIncrement, Modifier.padding(top = 8.dp), enabled = count < 10) {
//            Text("Add one")
//        }
//    }
//}

// [State Hoisting]
// TODO 12: Bandingkan dengan WaterCounter yang stateful
// Uncomment kode di bawah ini dan comment kode di atas untuk melihat hasilnya
//@Composable
//fun StatefulCounter(modifier: Modifier = Modifier) {
//    var count by rememberSaveable { mutableStateOf(0) }
//    StatelessCounter(count, { count++ }, modifier)
//}

// [State Hoisting]
// TODO 14: Buat StatelessCounter ke dalam StatefulCounter dan sekarang menjadi reusable
// Uncomment kode di bawah ini dan comment kode di atas untuk melihat hasilnya
//@Composable
//fun StatefulCounter() {
//    var waterCount by remember { mutableStateOf(0) }
//
//    var juiceCount by remember { mutableStateOf(0) }
//
//    StatelessCounter(waterCount, { waterCount++ })
//    StatelessCounter(juiceCount, { juiceCount++ })
//}