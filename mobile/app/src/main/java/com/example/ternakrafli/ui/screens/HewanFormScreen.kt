package com.example.ternakrafli.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ternakrafli.data.model.Hewan
import com.example.ternakrafli.data.model.HewanRequest
import com.example.ternakrafli.viewmodel.TernakViewModel

@Composable
fun HewanFormScreen(vm: TernakViewModel, item: Hewan?, onSaved: () -> Unit, onBack: () -> Unit) {
    var nama by remember { mutableStateOf(item?.nama.orEmpty()) }
    var jenis by remember { mutableStateOf(item?.jenis.orEmpty()) }
    var tanggal by remember { mutableStateOf(item?.tanggal_lahir.orEmpty()) }
    var harga by remember { mutableStateOf(item?.harga?.toString().orEmpty()) }
    var status by remember { mutableStateOf(item?.status ?: "tersedia") }
    var error by remember { mutableStateOf<String?>(null) }

    Column(
        Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Text(if (item == null) "Tambah Hewan" else "Edit Hewan", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(20.dp))
        OutlinedTextField(nama, { nama = it }, label = { Text("Nama") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
        Spacer(Modifier.height(10.dp))
        OutlinedTextField(jenis, { jenis = it }, label = { Text("Jenis") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
        Spacer(Modifier.height(10.dp))
        OutlinedTextField(tanggal, { tanggal = it }, label = { Text("Tanggal lahir (YYYY-MM-DD)") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
        Spacer(Modifier.height(10.dp))
        OutlinedTextField(harga, { harga = it.filter(Char::isDigit) }, label = { Text("Harga") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
        Spacer(Modifier.height(10.dp))
        Text("Status")
        Row { listOf("tersedia", "terjual").forEach { value ->
            Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                RadioButton(selected = status == value, onClick = { status = value }); Text(value)
            }
        } }
        error?.let { Text(it, color = MaterialTheme.colorScheme.error) }
        Spacer(Modifier.height(16.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            OutlinedButton(onClick = onBack, modifier = Modifier.weight(1f)) { Text("Batal") }
            Button(onClick = {
                val price = harga.toIntOrNull()
                error = when {
                    nama.isBlank() || jenis.isBlank() -> "Nama dan jenis wajib diisi"
                    price == null -> "Harga wajib berupa angka"
                    else -> null
                }
                if (error == null) {
                    vm.save(HewanRequest(nama, jenis, tanggal.ifBlank { null }, price!!, status), item?.id)
                    onSaved()
                }
            }, modifier = Modifier.weight(1f)) { Text("Simpan") }
        }
    }
}
