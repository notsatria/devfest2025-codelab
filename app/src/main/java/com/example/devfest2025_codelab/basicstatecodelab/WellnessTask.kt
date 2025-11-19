package com.example.devfest2025_codelab.basicstatecodelab

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

// TODO 17: Buatlah data class WellnessTask dengan properti id dan label
//data class WellnessTask(val id: Int, val label: String)

// [State in ViewModel]
// TODO 26: Modifikasi data class WellnessTask untuk menambahkan properti checked
//data class WellnessTask(val id: Int, val label: String, var checked: Boolean = false)

// [State in ViewModel]
// TODO 31: Solusi alternatif: Gunakan MutableState untuk properti checked
//data class WellnessTask(val id: Int, val label: String, val checked: MutableState<Boolean> = mutableStateOf(false)

// atau gunakan class
//class WellnessTask(
//    val id: Int,
//    val label: String,
//    initialChecked: Boolean = false
//) {
//    var checked by mutableStateOf(initialChecked)
//}
