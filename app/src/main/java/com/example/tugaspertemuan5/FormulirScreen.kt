package com.example.tugaspertemuan5

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import java.net.URLEncoder

@Composable
fun FormulirScreen(navController: NavController) {
    // State untuk setiap input
    var nama by remember { mutableStateOf("") }
    var jenisKelamin by remember { mutableStateOf("") }
    var status by remember { mutableStateOf("") }
    var alamat by remember { mutableStateOf("") }

    // Layout utama
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Judul formulir
        Text("Formulir Pendaftaran", style = MaterialTheme.typography.titleLarge)

        Spacer(modifier = Modifier.height(16.dp))

        // Input nama lengkap
        OutlinedTextField(
            value = nama,
            onValueChange = { nama = it },
            label = { Text("Nama Lengkap") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))


        Text("Jenis Kelamin")
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            // Laki-laki
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = jenisKelamin == "Laki-laki",
                    onClick = { jenisKelamin = "Laki-laki" }
                )
                Text("Laki-laki")
            }


            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = jenisKelamin == "Perempuan",
                    onClick = { jenisKelamin = "Perempuan" }
                )
                Text("Perempuan")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))


        Text("Status Perkawinan")
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            // Janda
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(selected = status == "Janda", onClick = { status = "Janda" })
                Text("Janda")
            }

            // Lajang
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(selected = status == "Lajang", onClick = { status = "Lajang" })
                Text("Lajang")
            }

            // Duda
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(selected = status == "Duda", onClick = { status = "Duda" })
                Text("Duda")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Input alamat lengkap
        OutlinedTextField(
            value = alamat,
            onValueChange = { alamat = it },
            label = { Text("Alamat Lengkap") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Tombol submit (LOGIKA PENGIRIMAN DATA)
        Button(
            onClick = {
                // Gunakan URLEncoder untuk memastikan spasi dan karakter lain terbaca di URL
                val encodedNama = URLEncoder.encode(nama, "UTF-8")
                val encodedAlamat = URLEncoder.encode(alamat, "UTF-8")

                // Navigasi ke ListScreen dengan membawa data sebagai argumen
                navController.navigate("list/$encodedNama/$jenisKelamin/$status/$encodedAlamat")
            },
            // Hanya izinkan submit jika nama dan alamat tidak kosong
            enabled = nama.isNotBlank() && alamat.isNotBlank()
        ) {
            Text("Submit")
        }
    }
}