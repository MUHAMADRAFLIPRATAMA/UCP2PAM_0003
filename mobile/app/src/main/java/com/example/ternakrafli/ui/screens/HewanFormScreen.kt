package com.example.ternakrafli.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import com.example.ternakrafli.R
import com.example.ternakrafli.data.model.Hewan
import com.example.ternakrafli.data.model.HewanRequest
import com.example.ternakrafli.viewmodel.TernakViewModel

@Composable
fun HewanFormScreen(vm: TernakViewModel, item: Hewan?, onSaved: () -> Unit, onBack: () -> Unit) {
    val availableStatus = stringResource(R.string.available)
    val soldStatus = stringResource(R.string.sold)
    val requiredNameType = stringResource(R.string.required_name_type)
    val numericPriceRequired = stringResource(R.string.numeric_price_required)
    var nama by remember { mutableStateOf(item?.nama.orEmpty()) }
    var jenis by remember { mutableStateOf(item?.jenis.orEmpty()) }
    var tanggal by remember { mutableStateOf(item?.tanggal_lahir.orEmpty()) }
    var harga by remember { mutableStateOf(item?.harga?.toString().orEmpty()) }
    var status by remember { mutableStateOf(item?.status ?: availableStatus) }
    var error by remember { mutableStateOf<String?>(null) }

    Column(
        Modifier
            .fillMaxSize()
            .padding(dimensionResource(R.dimen.form_screen_padding))
    ) {
        Text(
            stringResource(if (item == null) R.string.add_animal_title else R.string.edit_animal_title),
            style = MaterialTheme.typography.headlineMedium
        )
        Spacer(Modifier.height(dimensionResource(R.dimen.form_title_spacing)))
        OutlinedTextField(
            value = nama,
            onValueChange = { nama = it },
            label = { Text(stringResource(R.string.name)) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        Spacer(Modifier.height(dimensionResource(R.dimen.small_spacing)))
        OutlinedTextField(
            value = jenis,
            onValueChange = { jenis = it },
            label = { Text(stringResource(R.string.type)) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        Spacer(Modifier.height(dimensionResource(R.dimen.small_spacing)))
        OutlinedTextField(
            value = tanggal,
            onValueChange = { tanggal = it },
            label = { Text(stringResource(R.string.birth_date)) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        Spacer(Modifier.height(dimensionResource(R.dimen.small_spacing)))
        OutlinedTextField(
            value = harga,
            onValueChange = { harga = it.filter(Char::isDigit) },
            label = { Text(stringResource(R.string.price)) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        Spacer(Modifier.height(dimensionResource(R.dimen.small_spacing)))
        Text(stringResource(R.string.status))
        Row { listOf(availableStatus, soldStatus).forEach { value ->
            Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                RadioButton(selected = status == value, onClick = { status = value }); Text(value)
            }
        } }
        error?.let { Text(it, color = MaterialTheme.colorScheme.error) }
        Spacer(Modifier.height(dimensionResource(R.dimen.section_spacing)))
        Row(horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.form_button_spacing))) {
            OutlinedButton(onClick = onBack, modifier = Modifier.weight(1f)) { Text(stringResource(R.string.cancel)) }
            Button(onClick = {
                val price = harga.toIntOrNull()
                error = when {
                    nama.isBlank() || jenis.isBlank() -> requiredNameType
                    price == null -> numericPriceRequired
                    else -> null
                }
                if (error == null) {
                    vm.save(HewanRequest(nama, jenis, tanggal.ifBlank { null }, price!!, status), item?.id)
                    onSaved()
                }
            }, modifier = Modifier.weight(1f)) { Text(stringResource(R.string.save)) }
        }
    }
}
