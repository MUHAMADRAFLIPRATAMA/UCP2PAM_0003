package com.example.ternakrafli.data.api

import com.example.ternakrafli.data.model.*
import retrofit2.http.*

interface TernakApi {
    @POST("api/v1/auth/login")
    suspend fun login(@Body body: LoginRequest): LoginResponse

    @POST("api/v1/auth/register")
    suspend fun register(@Body body: RegisterRequest): ApiResponse<User>

    @GET("api/v1/hewan")
    suspend fun getHewan(): ApiResponse<List<Hewan>>

    @GET("api/v1/hewan/search")
    suspend fun searchHewan(
        @Query("nama") nama: String? = null,
        @Query("jenis") jenis: String? = null
    ): ApiResponse<List<Hewan>>

    @POST("api/v1/hewan")
    suspend fun create(@Body body: HewanRequest): ApiResponse<Hewan>

    @PUT("api/v1/hewan/{id}")
    suspend fun update(@Path("id") id: Int, @Body body: HewanRequest): ApiResponse<Hewan>

    @DELETE("api/v1/hewan/{id}")
    suspend fun delete(@Path("id") id: Int): ApiResponse<Unit>
}
