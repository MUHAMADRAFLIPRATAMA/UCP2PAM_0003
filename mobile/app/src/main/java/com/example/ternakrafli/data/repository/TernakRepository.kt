package com.example.ternakrafli.data.repository

import com.example.ternakrafli.data.api.ApiClient
import com.example.ternakrafli.data.api.Session
import com.example.ternakrafli.data.model.*

class TernakRepository {
    private val api = ApiClient.api
    suspend fun login(email: String, password: String): String {
        val response = api.login(LoginRequest(email, password))
        val token = response.token ?: response.accessToken ?: error(response.message ?: "Login gagal")
        Session.token = token
        return token
    }

    suspend fun register(username: String, email: String, password: String) =
        api.register(RegisterRequest(username, email, password))

    suspend fun getHewan() = api.getHewan().data.orEmpty()

    suspend fun searchHewan(nama: String? = null, jenis: String? = null) =
        api.searchHewan(nama, jenis).data.orEmpty()

    suspend fun create(request: HewanRequest) = api.create(request).data

    suspend fun update(id: Int, request: HewanRequest) = api.update(id, request).data

    suspend fun delete(id: Int) = api.delete(id)

    fun logout() {
        Session.token = null
    }
}
