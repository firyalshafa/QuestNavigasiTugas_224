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
fun ListScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Judul halaman
        Text(
            text = "List Daftar Peserta",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Data peserta 1
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("NAMA LENGKAP")
                Text("Andrea Kimi Antonelli", fontStyle = FontStyle.Italic)
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Data peserta 2
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("JENIS KELAMIN")
                Text("Laki-laki", fontStyle = FontStyle.Italic)
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Data peserta 3
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("STATUS PERKAWINAN")
                Text("Lajang", fontStyle = FontStyle.Italic)
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Data peserta 4
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("ALAMAT")
                Text("Bologna, Italia", fontStyle = FontStyle.Italic)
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

        // Tombol ke formulir
        Button(
            onClick = { navController.navigate("formulir") },
            modifier = Modifier.fillMaxWidth(0.7f)
        ) {
            Text("Formulir Pendaftaran")
        }
    }
}
