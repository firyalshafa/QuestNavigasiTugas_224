package com.example.tugaspertemuan5

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController


@Composable
fun ListScreen(
    navController: NavController,
    nama: String,
    jk: String,
    status: String,
    alamat: String
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Judul halaman
        Text(
            text = "Data Peserta", // Ubah judul agar lebih sesuai
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Data peserta 1 - NAMA (Menggunakan data dari argumen)
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("NAMA LENGKAP")
                Text(nama, fontStyle = FontStyle.Italic)
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Data peserta 2 - JENIS KELAMIN (Menggunakan data dari argumen)
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("JENIS KELAMIN")
                Text(jk, fontStyle = FontStyle.Italic)
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Data peserta 3 - STATUS PERKAWINAN (Menggunakan data dari argumen)
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("STATUS PERKAWINAN")
                Text(status, fontStyle = FontStyle.Italic)
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Data peserta 4 - ALAMAT (Menggunakan data dari argumen)
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("ALAMAT")
                Text(alamat, fontStyle = FontStyle.Italic)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Tombol kembali ke beranda
        Button(
            onClick = { navController.navigate("beranda") },
            modifier = Modifier.fillMaxWidth(0.7f)
        ) {
            Text("Beranda")
        }

        Spacer(modifier = Modifier.height(8.dp))


        Button(
            onClick = { navController.navigate("formulir") },
            modifier = Modifier.fillMaxWidth(0.7f)
        ) {
            Text("Formulir Pendaftaran Baru")
        }
    }
}