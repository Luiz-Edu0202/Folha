package com.folha.app.viewmodel

import com.folha.app.BuildConfig
import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import com.folha.app.api.RetrofitClient
import com.folha.app.model.Book
import com.folha.app.model.BookItem
import com.folha.app.model.Club
import com.folha.app.model.GoogleBooksResponse
import com.folha.app.ui.theme.*
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response


class FolhaViewModel : ViewModel() {
    var books by mutableStateOf(
        listOf(
            Book(1, "Torto arado", "Itamar Vieira Junior", Dourado, isTrending = true),
            Book(2, "A hora da estrela", "Clarice Lispector", VerdeFloresta, isTrending = true),
            Book(3, "Tudo é rio", "Carla Madeira", Terracota, isTrending = true)
        )
    )

    var clubs by mutableStateOf(
        listOf(
            Club(1, "Entre páginas", "Torto arado", "17 out. · sábado, às 15h", "Café das Letras · Pinheiros", true),
            Club(2, "Leituras de domingo", "A hora da estrela", "25 out. · domingo, às 10h", "Livraria Jardim · Vila Mariana", false)
        )
    )

    // Dados mockados da Meta
    var booksRead by mutableStateOf(8)
    var totalBooks by mutableStateOf(12)
    var dailyGoal by mutableStateOf("Ler 20 minutos por dia")
    var dailyProgress by mutableStateOf("Outubro · 5 de 7 dias nesta semana")

    // Lista mockada da Fila de Leitura
    var readingQueue by mutableStateOf(
        listOf(
            Triple("01", "Torto arado", "Lendo agora · página 86 de 264"),
            Triple("02", "Tudo é rio", "Próxima leitura · 210 páginas"),
            Triple("03", "O avesso da pele", "Na sequência · 208 páginas")
        )
    )

    fun joinClub(clubId: Int) {
        clubs = clubs.map { if (it.id == clubId) it.copy(isJoined = !it.isJoined) else it }
    }
    // Novas variáveis para a Busca
    var searchQuery by mutableStateOf("")
    var searchResults by mutableStateOf<List<BookItem>>(emptyList())
    var isSearching by mutableStateOf(false)

    fun searchBooks(query: String) {
        if (query.isBlank()) return
        isSearching = true
        searchQuery = query

        RetrofitClient.api.searchBooks(query, BuildConfig.GOOGLE_BOOKS_API_KEY).enqueue(object : Callback<GoogleBooksResponse> {
            override fun onResponse(
                call: Call<GoogleBooksResponse>,
                response: Response<GoogleBooksResponse>
            ) {
                isSearching = false
                searchResults = response.body()?.items ?: emptyList()
            }

            override fun onFailure(call: Call<com.folha.app.model.GoogleBooksResponse>, t: Throwable) {
                isSearching = false
                searchResults = emptyList()
                Log.e("API_ERROR", t.message.toString())
            }
        })
    }
}