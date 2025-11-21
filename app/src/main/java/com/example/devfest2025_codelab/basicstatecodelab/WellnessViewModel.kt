package com.example.devfest2025_codelab.basicstatecodelab

import androidx.compose.runtime.toMutableStateList
import androidx.lifecycle.ViewModel

// [State in ViewModel]
// TODO 24: Buatlah WellnessViewModel untuk mengelola state daftar tugas
//class WellnessViewModel : ViewModel() {
//    private val _tasks = getWellnessTasks().toMutableStateList()
//    val tasks: List<WellnessTask>
//        get() = _tasks
//
//
//    fun remove(item: WellnessTask) {
//        _tasks.remove(item)
//    }
//
//    // TODO 28: Tambahkan fungsi untuk mengubah status checked pada tugas
////    fun changeTaskChecked(item: WellnessTask, checked: Boolean) {
////        _tasks.find { it.id == item.id }?.let { task ->
////            task.checked = checked
////        }
////    }
//}
//
//private fun getWellnessTasks() = List(30) { i -> WellnessTask(i, "Task # $i") }