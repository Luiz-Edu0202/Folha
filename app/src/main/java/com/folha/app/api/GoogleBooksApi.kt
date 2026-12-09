package com.folha.app.api

import com.folha.app.model.GoogleBooksResponse
import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

interface GoogleBooksApi {
    // Deixe a URL limpa
    @GET("books/v1/volumes")
    fun searchBooks(
        @Query("q") query: String,
        @Query("key") apiKey: String // <-- A chave entra como parâmetro
    ): Call<GoogleBooksResponse>
}

// Instância do Retrofit
object RetrofitClient {
    private const val BASE_URL = "https://www.googleapis.com/"

    val api: GoogleBooksApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(GoogleBooksApi::class.java)
    }
}