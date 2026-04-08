package com.example.task1

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Car(
    val name: String,
    val price: Double,
    val imageResId: Int
) : Parcelable
