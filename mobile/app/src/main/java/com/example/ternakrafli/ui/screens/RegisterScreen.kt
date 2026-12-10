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
fun RegisterScreen(vm: TernakViewModel, onRegistered: () -> Unit, onBack: () -> Unit) {
    var username by remember { mutableStateOf("") }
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
            stringResource(R.string.register_title),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(Modifier.height(dimensionResource(R.dimen.register_title_spacing)))
        OutlinedTextField(
            value = username,
            onValueChange = { username = it },
            label = { Text(stringResource(R.string.username)) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        Spacer(Modifier.height(dimensionResource(R.dimen.control_spacing)))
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
            enabled = !state.loading &&
                username.isNotBlank() &&
                email.contains("@") &&
                password.length >= 8,
            onClick = { vm.register(username, email, password, onRegistered) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(if (state.loading) R.string.register_loading else R.string.register))
        }
        TextButton(onClick = onBack, modifier = Modifier.fillMaxWidth()) {
            Text(stringResource(R.string.login_prompt))
        }
    }
}
