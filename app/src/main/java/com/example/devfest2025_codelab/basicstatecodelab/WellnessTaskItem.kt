package com.example.devfest2025_codelab.basicstatecodelab

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// [Composing State]
// TODO 8: Buatlah composable WellnessTaskItem yang menampilkan nama tugas, checkbox, dan tombol hapus
// Uncomment kode di bawah ini untuk melihat hasilnya
//@Composable
//fun WellnessTaskItem(
//    taskName: String,
//    onClose: () -> Unit,
//    modifier: Modifier = Modifier
//) {
//    Row(
//        modifier = modifier, verticalAlignment = Alignment.CenterVertically
//    ) {
//        Text(
//            modifier = Modifier.weight(1f).padding(start = 16.dp),
//            text = taskName
//        )
//        IconButton(onClick = onClose) {
//            Icon(Icons.Filled.Close, contentDescription = "Close")
//        }
//    }
//}

// [Work with list and State Hoisting]
// TODO 15: Tambahkan Checkbox untuk menandai tugas telah selesai
// Uncomment kode di bawah ini dan comment kode di atas untuk melihat hasilnya
//@Composable
//fun WellnessTaskItem(
//    taskName: String,
//    checked: Boolean,
//    onCheckedChange: (Boolean) -> Unit,
//    onClose: () -> Unit,
//    modifier: Modifier = Modifier
//) {
//    Row(
//        modifier = modifier, verticalAlignment = Alignment.CenterVertically
//    ) {
//        Text(
//            modifier = Modifier
//                .weight(1f)
//                .padding(start = 16.dp),
//            text = taskName
//        )
//        Checkbox(
//            checked = checked,
//            onCheckedChange = onCheckedChange
//        )
//        IconButton(onClick = onClose) {
//            Icon(Icons.Filled.Close, contentDescription = "Close")
//        }
//    }
//}

// [Work with list and State Hoisting]
// TODO 16: Buatlah versi Stateful dari WellnessTaskItem untuk mengelola state checkbox secara internal
// Uncomment kode di bawah ini dan biarkan kode di atas untuk melihat hasilnya
//@Composable
//fun WellnessTaskItem(taskName: String, modifier: Modifier = Modifier) {
//// TODO 20: Ubah ke rememberSavable
//// Cek configuration change dengan merotasi layar, state checkbox akan tetap terjaga
//    var checkedState by remember { mutableStateOf(false) }
//
//    WellnessTaskItem(
//        taskName = taskName,
//        checked = checkedState,
//        onCheckedChange = { newValue -> checkedState = newValue },
//        onClose = {}, // we will implement this later!
//        modifier = modifier,
//    )
//}

// [Observable State and MutableStateList]
// TODO 23: Tambahkan parameter onClose ke dalam versi Stateful dari WellnessTaskItem
// Uncommenct kode di bawah ini dan biarkan kode di atas untuk melihat hasilnya
//@Composable
//fun WellnessTaskItem(
//    taskName: String, onClose: () -> Unit, modifier: Modifier = Modifier
//) {
//    var checkedState by rememberSaveable { mutableStateOf(false) }
//
//    WellnessTaskItem(
//        taskName = taskName,
//        checked = checkedState,
//        onCheckedChange = { newValue -> checkedState = newValue },
//        onClose = onClose,
//        modifier = modifier,
//    )
//}

// [State in ViewModel]
// TODO 31: Gunakan versi stateless dari WellnessTaskItem di dalam WellnessTasksList
// Uncomment kode di bawah ini dan comment kode di atas untuk melihat hasilnya
//@Composable
//fun WellnessTaskItem(
//    taskName: String,
//    checked: Boolean,
//    onCheckedChange: (Boolean) -> Unit,
//    onClose: () -> Unit,
//    modifier: Modifier = Modifier
//) {
//    Row(
//        modifier = modifier, verticalAlignment = Alignment.CenterVertically
//    ) {
//        Text(
//            modifier = Modifier
//                .weight(1f)
//                .padding(start = 16.dp),
//            text = taskName
//        )
//        Checkbox(
//            checked = checked,
//            onCheckedChange = onCheckedChange
//        )
//        IconButton(onClick = onClose) {
//            Icon(Icons.Filled.Close, contentDescription = "Close")
//        }
//    }
//}