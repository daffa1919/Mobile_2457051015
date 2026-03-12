package com.example.tugaslkp3

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            WisataScreen()
        }
    }
}

@Composable
fun WisataScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Daftar Tempat Wisata Indonesia",
            fontSize = 24.sp,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        WisataItem("Pulau Bali", R.drawable.bali)
        WisataItem("Raja Ampat", R.drawable.rajaampat)
        WisataItem("Gunung Bromo", R.drawable.bromo)
        WisataItem("Candi Borobudur", R.drawable.borobudur)
        WisataItem("Labuan Bajo", R.drawable.labuanbajo)
    }
}

@Composable
fun WisataItem(nama: String, gambar: Int) {

    val context = LocalContext.current

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp),
        shape = RoundedCornerShape(12.dp)
    ) {

        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Image(
                painter = painterResource(id = gambar),
                contentDescription = nama,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = nama,
                fontSize = 18.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = {
                    Toast.makeText(context, "Anda memilih $nama", Toast.LENGTH_SHORT).show()
                }
            ) {
                Text("Lihat Detail")
            }
        }
    }
}