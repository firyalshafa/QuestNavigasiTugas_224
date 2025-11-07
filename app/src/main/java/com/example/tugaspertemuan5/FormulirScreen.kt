package com.example.tugaspertemuan5

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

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

        Spacer(modifier = Modifier.height(8.dp))

        // Jenis kelamin
        Text("Jenis Kelamin")
        Row {
            RadioButton(
                selected = jenisKelamin == "Laki-laki",
                onClick = { jenisKelamin = "Laki-laki" }
            )
            Text("Laki-laki")

            Spacer(modifier = Modifier.width(16.dp))

            RadioButton(
                selected = jenisKelamin == "Perempuan",
                onClick = { jenisKelamin = "Perempuan" }
            )
            Text("Perempuan")
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Status perkawinan
        Text("Status Perkawinan")
        Row {
            RadioButton(selected = status == "Janda", onClick = { status = "Janda" })
            Text("Janda")

            Spacer(modifier = Modifier.width(16.dp))

            RadioButton(selected = status == "Lajang", onClick = { status = "Lajang" })
            Text("Lajang")

            Spacer(modifier = Modifier.width(16.dp))

            RadioButton(selected = status == "Duda", onClick = { status = "Duda" })
            Text("Duda")
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Input alamat lengkap
        OutlinedTextField(
            value = alamat,
            onValueChange = { alamat = it },
            label = { Text("Alamat Lengkap") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Tombol submit
        Button(onClick = { navController.navigate("list") }) {
            Text("Submit")
        }
    }
}
