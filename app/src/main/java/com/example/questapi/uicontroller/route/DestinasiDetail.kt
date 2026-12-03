@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.questapi.uicontroller.route

import androidx.compose.material3.ExperimentalMaterial3Api
import com.example.questapi.modeldata.DataSiswa

sealed interface StatusUIDetail {
    data class Success(val satusiswa: DataSiswa) : StatusUIDetail
    object Error : StatusUIDetail
    object Loading : StatusUIDetail
}

