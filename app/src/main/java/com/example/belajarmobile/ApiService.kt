package com.example.belajarmobile

import retrofit2.Call
import retrofit2.http.GET

// Pertemuan 11 — Latihan 2: getUsers() diubah menjadi suspend function
// agar dapat dipanggil dari coroutine tanpa Call dan tanpa enqueue.
interface ApiService {
    @GET("users")
    suspend fun getUsers(): List<User>

    @GET("quotes")
    fun getQuotes(): Call<QuotesResponse>
}