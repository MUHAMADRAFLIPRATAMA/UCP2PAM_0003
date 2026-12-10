package com.example.ternakrafli.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import com.example.ternakrafli.R
import com.example.ternakrafli.viewmodel.TernakViewModel

@Composable
fun LoginScreen(vm: TernakViewModel, onSuccess: () -> Unit, onRegister: () -> Unit) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val state by vm.state.collectAsState()
    Column(
        Modifier
            .fillMaxSize()
            .padding(dimensionResource(R.dimen.auth_screen_padding)),
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            stringResource(R.string.login_title),
            style = MaterialTheme.typography.displaySmall,
            color = MaterialTheme.colorScheme.primary
        )
        Text(stringResource(R.string.login_subtitle), style = MaterialTheme.typography.bodyLarge)
        Spacer(Modifier.height(dimensionResource(R.dimen.auth_title_spacing)))
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text(stringResource(R.string.email)) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        Spacer(Modifier.height(dimensionResource(R.dimen.control_spacing)))
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text(stringResource(R.string.password)) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        state.error?.let {
            Text(
                it,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(top = dimensionResource(R.dimen.error_top_padding))
            )
        }
        Spacer(Modifier.height(dimensionResource(R.dimen.button_spacing)))
        Button(
            onClick = { vm.login(email, password, onSuccess) },
            enabled = !state.loading && email.isNotBlank() && password.isNotBlank(),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(if (state.loading) R.string.login_loading else R.string.login))
        }
        TextButton(onClick = onRegister, modifier = Modifier.fillMaxWidth()) {
            Text(stringResource(R.string.register_prompt))
        }
    }
}
