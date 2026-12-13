package com.example.techstore.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll

@Composable
fun FavoritesScreen(onBack: () -> Unit) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)) {
        TextButton(onClick = onBack) { Text("Назад") }
        Text("Избранное", fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Surface(shape = RoundedCornerShape(20.dp)) {
            Text("Отметка «В избранном» видна только в открытой карточке товара. " +
                "После выхода из карточки она сбрасывается.", Modifier.padding(20.dp))
        }
    }
}
