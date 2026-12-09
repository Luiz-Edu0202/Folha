package com.folha.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.DragHandle
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.folha.app.ui.theme.*
import com.folha.app.viewmodel.FolhaViewModel

@Composable
fun GoalsScreen(viewModel: FolhaViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Papel)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // Cabeçalho
        Text(
            text = "Metas de leitura",
            fontSize = 36.sp,
            fontFamily = FontFamily.Serif,
            color = VerdeTinta
        )
        Text(
            text = "Pequenos passos, muitas histórias.",
            fontSize = 16.sp,
            color = CinzaOliva
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Card Principal de Metas
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = VerdePrincipal),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "SUA META PARA 2026",
                        color = Color.White,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = "Editar meta",
                        tint = Color.White,
                        modifier = Modifier.size(16.dp)
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(verticalAlignment = Alignment.Bottom) {
                    Text(
                        text = "${viewModel.booksRead}",
                        color = Color.White,
                        fontSize = 48.sp,
                        fontFamily = FontFamily.Serif
                    )
                    Text(
                        text = " de ${viewModel.totalBooks} livros lidos",
                        color = Color.White,
                        fontSize = 16.sp,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Barra de Progresso
                LinearProgressIndicator(
                    progress = { viewModel.booksRead.toFloat() / viewModel.totalBooks.toFloat() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp),
                    color = Color(0xFFD7DFAB), // Cor "Lima Suave" do PDF
                    trackColor = Color.White.copy(alpha = 0.2f)
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "67% concluído · faltam 4 novas histórias.",
                    color = Color.White,
                    fontSize = 12.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Card da Meta Diária
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Marfim),
            border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(CinzaSalvia))
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.CalendarToday,
                    contentDescription = "Calendário",
                    tint = VerdePrincipal
                )
                Spacer(modifier = Modifier.width(16.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(text = viewModel.dailyGoal, fontWeight = FontWeight.Bold, color = VerdeTinta)
                    Text(text = viewModel.dailyProgress, fontSize = 12.sp, color = CinzaOliva)
                }
                Icon(
                    imageVector = Icons.Default.Edit,
                    contentDescription = "Editar",
                    tint = VerdePrincipal,
                    modifier = Modifier.size(20.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Fila de Leitura
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Sua ordem de leitura",
                fontSize = 24.sp,
                fontFamily = FontFamily.Serif,
                color = VerdeTinta
            )
            TextButton(onClick = { /* Adicionar livro */ }) {
                Text(text = "+ Adicionar", color = VerdePrincipal)
            }
        }

        Text(
            text = "Arraste pela alça para mudar a ordem.",
            fontSize = 14.sp,
            color = CinzaOliva,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        // Lista da Fila
        viewModel.readingQueue.forEach { (order, title, status) ->
            QueueItemCard(order, title, status)
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Botão de Nova Meta
        TextButton(
            onClick = { /* Adicionar nova meta */ },
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(Icons.Default.Add, contentDescription = null, tint = VerdePrincipal)
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = "Definir uma nova meta", color = VerdePrincipal, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
fun QueueItemCard(order: String, title: String, status: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        colors = CardDefaults.cardColors(containerColor = Marfim),
        border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(CinzaSalvia)),
        shape = RoundedCornerShape(8.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = order,
                color = Ocre,
                fontSize = 20.sp,
                fontFamily = FontFamily.Serif,
                modifier = Modifier.width(40.dp)
            )

            // Simulando a capa do livro
            Box(
                modifier = Modifier
                    .width(36.dp)
                    .height(52.dp)
                    .background(Dourado, RoundedCornerShape(4.dp))
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(text = title, fontWeight = FontWeight.Bold, color = VerdeTinta)
                Text(text = status, fontSize = 12.sp, color = CinzaOliva)
            }

            Icon(
                imageVector = Icons.Default.DragHandle,
                contentDescription = "Reordenar",
                tint = CinzaOliva
            )
        }
    }
}