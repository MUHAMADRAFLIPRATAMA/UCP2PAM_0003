package com.example.ternakrafli.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternakrafli.data.model.*
import com.example.ternakrafli.data.repository.TernakRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class TernakUiState(
    val loading: Boolean = false,
    val items: List<Hewan> = emptyList(),
    val error: String? = null,
    val loggedIn: Boolean = false
)

class TernakViewModel(private val repo: TernakRepository = TernakRepository()) : ViewModel() {
    private val _state = MutableStateFlow(TernakUiState())
    val state: StateFlow<TernakUiState> = _state

    fun login(email: String, password: String, done: () -> Unit) = viewModelScope.launch {
        _state.value = _state.value.copy(loading = true, error = null)
        runCatching { repo.login(email, password) }
            .onSuccess {
                _state.value = _state.value.copy(loading = false, loggedIn = true)
                done()
            }
            .onFailure {
                _state.value = _state.value.copy(loading = false, error = it.message)
            }
    }

    fun register(username: String, email: String, password: String, done: () -> Unit) = viewModelScope.launch {
        _state.value = _state.value.copy(loading = true, error = null)
        runCatching { repo.register(username, email, password) }
            .onSuccess {
                _state.value = _state.value.copy(loading = false)
                done()
            }
            .onFailure {
                _state.value = _state.value.copy(loading = false, error = it.message)
            }
    }

    fun load() = viewModelScope.launch {
        _state.value = _state.value.copy(loading = true)
        runCatching { repo.getHewan() }
            .onSuccess { _state.value = _state.value.copy(loading = false, items = it) }
            .onFailure { _state.value = _state.value.copy(loading = false, error = it.message) }
    }

    fun search(nama: String? = null, jenis: String? = null) = viewModelScope.launch {
        _state.value = _state.value.copy(loading = true, error = null)
        runCatching { repo.searchHewan(nama, jenis) }
            .onSuccess { _state.value = _state.value.copy(loading = false, items = it) }
            .onFailure { _state.value = _state.value.copy(loading = false, error = it.message) }
    }

    fun save(request: HewanRequest, id: Int? = null) = viewModelScope.launch {
        runCatching { if (id == null) repo.create(request) else repo.update(id, request) }
            .onSuccess { load() }
            .onFailure { _state.value = _state.value.copy(error = it.message) }
    }

    fun delete(id: Int) = viewModelScope.launch {
        runCatching { repo.delete(id) }
            .onSuccess { load() }
            .onFailure { _state.value = _state.value.copy(error = it.message) }
    }

    fun logout() {
        repo.logout()
        _state.value = TernakUiState()
    }
}
