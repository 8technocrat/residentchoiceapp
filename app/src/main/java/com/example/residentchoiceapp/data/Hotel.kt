package com.example.residentchoiceapp.data

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Hotel (
    @StringRes val stringResourceId : Int,
    @DrawableRes val  imageResourceId: Int,
    val charges: Int,
    val isAvailable: Boolean
)
data class Room(
    val hotelId: Int,            // Link to the hotel
    val roomName: String,
    val price: Int
)

