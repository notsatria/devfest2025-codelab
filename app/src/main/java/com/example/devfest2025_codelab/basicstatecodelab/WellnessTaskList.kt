package com.example.devfest2025_codelab.basicstatecodelab

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier

// TODO 18: Buatlah composable WellnessTaskList yang menampilkan daftar tugas menggunakan LazyColumn
// Uncomment kode di bawah ini untuk melihat hasilnya
//fun getWellnessTasks() = List(30) { i -> WellnessTask(i, "Task # $i") }
//
//@Composable
//fun WellnessTaskList(
//    modifier: Modifier = Modifier,
//    list: List<WellnessTask> = remember { getWellnessTasks() }
//) {
//    LazyColumn(
//        modifier = modifier
//    ) {
//        items(list) {task ->
//            WellnessTaskItem(taskName =  task.label)
//        }
//    }
//}

// [Observable State and MutableStateList]
// TODO 22: Modifikasi WellnessTasksList untuk menerima list tugas dan event onCloseTask dari luar
// Uncomment kode di bawah ini dan comment kode di atas untuk melihat hasilnya
//@Composable
//fun WellnessTasksList(
//    list: List<WellnessTask>,
//    onCloseTask: (WellnessTask) -> Unit,
//    modifier: Modifier = Modifier
//) {
//    LazyColumn(modifier = modifier) {
//        items(
//            items = list,
//            key = { task -> task.id }
//        ) { task ->
//            WellnessTaskItem(taskName = task.label, onClose = { onCloseTask(task) })
//        }
//    }
//}

// [State in ViewModel]
// TODO 30: Modifikasi WellnessTasksList untuk menerima event onCheckedTask dari luar
// Uncomment kode di bawah ini dan comment kode di atas untuk melihat hasilnya
//@Composable
//fun WellnessTasksList(
//    list: List<WellnessTask>,
//    onCheckedTask: (WellnessTask, Boolean) -> Unit,
//    onCloseTask: (WellnessTask) -> Unit,
//    modifier: Modifier = Modifier
//) {
//    LazyColumn(
//        modifier = modifier
//    ) {
//        items(
//            items = list,
//            key = { task -> task.id }
//        ) { task ->
//            WellnessTaskItem(
//                taskName = task.label,
//                checked = task.checked,
//                onCheckedChange = { checked -> onCheckedTask(task, checked) },
//                onClose = { onCloseTask(task) }
//            )
//        }
//    }
//}