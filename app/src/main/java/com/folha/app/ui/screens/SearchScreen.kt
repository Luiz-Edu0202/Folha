package com.folha.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.folha.app.model.BookItem
import com.folha.app.ui.theme.*
import com.folha.app.viewmodel.FolhaViewModel

@Composable
fun SearchScreen(viewModel: FolhaViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Papel)
            .padding(16.dp)
    ) {
        Text(
            text = "Cada leitura, uma voz.",
            fontSize = 32.sp,
            fontFamily = FontFamily.Serif,
            color = VerdeTinta
        )
        Text(
            text = "Encontre um livro para começar.",
            fontSize = 16.sp,
            color = CinzaOliva
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Campo de Busca
        OutlinedTextField(
            value = viewModel.searchQuery,
            onValueChange = { viewModel.searchQuery = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Buscar por título ou autor...") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Buscar") },
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = VerdePrincipal,
                unfocusedBorderColor = CinzaSalvia,
                focusedContainerColor = Marfim,
                unfocusedContainerColor = Marfim
            ),
            trailingIcon = {
                Button(
                    onClick = { viewModel.searchBooks(viewModel.searchQuery) },
                    colors = ButtonDefaults.buttonColors(containerColor = VerdePrincipal)
                ) {
                    Text("Buscar")
                }
            }
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Estado de Carregamento
        if (viewModel.isSearching) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = VerdePrincipal)
            }
        }
        // Lista de Resultados
        else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(viewModel.searchResults) { book ->
                    BookResultItem(book)
                }
            }
        }
    }
}

@Composable
fun BookResultItem(book: BookItem) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Marfim),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Capa do Livro
            AsyncImage(
                model = book.volumeInfo.imageLinks?.thumbnail?.replace("http://", "https://"),
                contentDescription = "Capa do livro",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .width(60.dp)
                    .height(90.dp)
                    .background(CinzaSalvia, RoundedCornerShape(4.dp))
            )

            Spacer(modifier = Modifier.width(16.dp))

            // Informações
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = book.volumeInfo.title ?: "Título Desconhecido",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    color = VerdeTinta
                )
                Text(
                    text = book.volumeInfo.authors?.joinToString(", ") ?: "Autor Desconhecido",
                    fontSize = 14.sp,
                    color = CinzaOliva,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                // Botão de Adicionar aos Favoritos (Ação Futura)
                TextButton(
                    onClick = { /* TODO: Salvar no Firebase */ },
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Text("+ Adicionar à estante", color = VerdePrincipal, fontSize = 12.sp)
                }
            }
        }
    }
}