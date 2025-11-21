package com.example.devfest2025_codelab.basicstatecodelab

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.toMutableStateList
import androidx.compose.ui.Modifier
//import androidx.lifecycle.viewmodel.compose.viewModel

// [Composing State]
// TODO 2: Panggil WaterCounter di dalam WellnessScreen
// Uncomment kode di bawah ini untuk melihat hasilnya
//@Composable
//fun WellnessScreen(modifier: Modifier = Modifier) {
//   WaterCounter(modifier)
//}

// [State Hoisting]
// TODO 13: WellnessScreen menampilkan StatefulCounter
// Uncomment kode di bawah ini dan comment kode di atas untuk melihat hasilnya
//@Composable
//fun WellnessScreen(modifier: Modifier = Modifier) {
//    StatefulCounter(modifier)
//}

// [Work with list and State Hoisting]
// TODO 19: Tambahkan WellnessTasksList di dalam WellnessScreen
// Coba untuk check beberapa item di dalam list, lalu scroll ke atas dan ke bawah untuk melihat apakah state checkbox tetap terjaga
// Uncomment kode di bawah ini dan comment kode di atas untuk melihat hasilnya
//@Composable
//fun WellnessScreen(modifier: Modifier = Modifier) {
//    Column(modifier = modifier) {
//        StatefulCounter()
//        WellnessTasksList()
//    }
//}

// [Observable State and MutableStateList]
// TODO 21: Gunakan remember dan toMutableStateList untuk membuat list tugas yang dapat diobservasi di dalam WellnessScreen
// Uncomment kode di bawah ini dan comment kode di atas untuk melihat hasilnya
//@Composable
//fun WellnessScreen(modifier: Modifier = Modifier) {
//    Column(modifier = modifier) {
//        StatefulCounter()
//
//        val list = remember { getWellnessTasks().toMutableStateList() }
//        WellnessTasksList(list = list, onCloseTask = { task -> list.remove(task) })
//    }
//}
//
//private fun getWellnessTasks() = List(30) { i -> WellnessTask(i, "Task # $i") }

// [State in ViewModel]
// TODO 26: Gunakan WellnessViewModel di dalam WellnessScreen untuk mendapatkan daftar tugas dan mengelola event penghapusan tugas
// Uncomment kode di bawah ini dan comment kode di atas untuk melihat hasilnya
//@Composable
//fun WellnessScreen(
//    modifier: Modifier = Modifier,
//    wellnessViewModel: WellnessViewModel = viewModel()
//) {
//    Column(modifier = modifier) {
//        StatefulCounter()
//
//        WellnessTasksList(
//            list = wellnessViewModel.tasks,
//            onCloseTask = { task -> wellnessViewModel.remove(task) })
//    }
//}

// [Updating State in ViewModel]
// TODO 29: Tambahkan pengelolaan perubahan status checked pada tugas di dalam Wellness
// Uncomment kode di bawah ini dan comment kode di atas untuk melihat hasilnya
//@Composable
//fun WellnessScreen(
//    modifier: Modifier = Modifier,
//    wellnessViewModel: WellnessViewModel = viewModel()
//) {
//    Column(modifier = modifier) {
//        StatefulCounter()
//
//        WellnessTasksList(
//            list = wellnessViewModel.tasks,
//            onCheckedTask = { task, checked ->
//                wellnessViewModel.changeTaskChecked(task, checked)
//            },
//            onCloseTask = { task ->
//                wellnessViewModel.remove(task)
//            }
//        )
//    }
//}