package com.example.residentchoiceapp.data

import com.example.residentchoiceapp.R

object DataSource {
    fun loadHotels(): List<Hotel>{
        return listOf<Hotel>(
            Hotel(R.string.h1, R.drawable.h1, 3600, true),
            Hotel(R.string.h2, R.drawable.h2, 2200, true),
            Hotel(R.string.h3, R.drawable.h3, 3600, true),
            Hotel(R.string.h4, R.drawable.h4, 3600, true),
            Hotel(R.string.h5, R.drawable.h5,  2200, true),
            Hotel(R.string.h6, R.drawable.h6, 2200, true),
            Hotel(R.string.h7, R.drawable.h7, 3600, false),
            )
    }
    fun loadRooms(): List<Room> {
        return listOf(
            Room(1, "Deluxe Room", 1500),
            Room(2, "Executive Suite", 2500),
            Room(3, "Standard Room", 1000),
            Room(4, "Family Room", 1700),
            Room(5, "Honeymoon Suite", 3000),
            Room(6, "Deluxe Room", 1500),
            Room(7, "Executive Suite", 2500)
        )
    }

}