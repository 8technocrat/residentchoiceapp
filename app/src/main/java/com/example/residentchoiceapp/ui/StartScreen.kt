package com.example.residentchoiceapp.ui
import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.residentchoiceapp.data.DataSource
import com.example.residentchoiceapp.data.Hotel


@Composable

fun StartScreen(){
    val context= LocalContext.current

    LazyVerticalGrid(columns = GridCells.Adaptive(minSize = 128.dp)) {
        items(DataSource.loadHotels()) { hotel ->
            HotelCard(hotel = hotel, context = context)
        }
    }

    }







@Composable

fun HotelCard(hotel: Hotel, context: Context) {
    Card(
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Image(
                painter = painterResource(id = hotel.imageResourceId),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp
                         )
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = stringResource(id = hotel.stringResourceId),
                fontSize = 15.sp
            )
            Text(
                text = "₹${hotel.charges}/night",
                fontSize = 15.sp
            )
            Text(
                text = if (hotel.isAvailable) "Available" else "Sold",
                color = if (hotel.isAvailable) Color.Green else Color.Red,
                fontSize = 15.sp
            )
        }
    }
}
