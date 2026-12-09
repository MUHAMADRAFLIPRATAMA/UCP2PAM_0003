package com.example.ternakrafli.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ternakrafli.data.model.Hewan
import com.example.ternakrafli.viewmodel.TernakViewModel

@Composable
fun HomeScreen(vm: TernakViewModel, onLogout: () -> Unit, onAdd: () -> Unit, onEdit: (Hewan) -> Unit) {
    val state by vm.state.collectAsState()
    LaunchedEffect(Unit) { vm.load() }
    Column(
        Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Column { Text("Katalog Ternak", style = MaterialTheme.typography.headlineMedium); Text("Data terbaru peternakan") }
            TextButton(onClick = { vm.logout(); onLogout() }) { Text("Keluar") }
        }
        Spacer(Modifier.height(12.dp))
        Button(onClick = onAdd, modifier = Modifier.fillMaxWidth()) { Text("+ Tambah Hewan") }
        Spacer(Modifier.height(16.dp))
        if (state.loading) LinearProgressIndicator(Modifier.fillMaxWidth())
        state.error?.let { Text(it, color = MaterialTheme.colorScheme.error) }
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(state.items, key = { it.id }) { item -> HewanCard(item, onDelete = { vm.delete(item.id) }, onEdit = { onEdit(item) }) }
        }
    }
}

@Composable
private fun HewanCard(item: Hewan, onDelete: () -> Unit, onEdit: () -> Unit) {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp)) {
            Text(item.nama, style = MaterialTheme.typography.titleLarge)
            Text("${item.jenis} • ${item.status}")
            Text("Rp ${"%,d".format(item.harga).replace(',', '.')}", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                TextButton(onClick = onEdit) { Text("Edit") }
                TextButton(onClick = onDelete) { Text("Hapus") }
            }
        }
    }
}
