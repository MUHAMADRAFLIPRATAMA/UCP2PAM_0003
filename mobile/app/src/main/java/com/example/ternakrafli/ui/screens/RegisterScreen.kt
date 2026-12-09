package com.example.ternakrafli.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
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
            .padding(28.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("Buat Akun", style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.primary)
        Spacer(Modifier.height(24.dp))
        OutlinedTextField(username, { username = it }, label = { Text("Username") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(email, { email = it }, label = { Text("Email") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(password, { password = it }, label = { Text("Password") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
        state.error?.let { Text(it, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(top = 12.dp)) }
        Spacer(Modifier.height(20.dp))
        Button(enabled = !state.loading && username.isNotBlank() && email.contains("@") && password.length >= 8, onClick = { vm.register(username, email, password, onRegistered) }, modifier = Modifier.fillMaxWidth()) {
            Text(if (state.loading) "Mendaftarkan..." else "Daftar")
        }
        TextButton(onClick = onBack, modifier = Modifier.fillMaxWidth()) { Text("Sudah punya akun? Masuk") }
    }
}
