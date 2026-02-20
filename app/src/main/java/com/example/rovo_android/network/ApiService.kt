package com.example.rovo_android.network

import com.example.rovo_android.data.model.User
import retrofit2.http.GET

interface ApiService {
    @GET("users")
    suspend fun getUsers(): List<User>
}