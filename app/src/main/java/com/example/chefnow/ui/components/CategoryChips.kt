package com.example.chefnow.ui.components

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.chefnow.ui.theme.AgridoceColor
import com.example.chefnow.ui.theme.DoceColor
import com.example.chefnow.ui.theme.SalgadoColor

data class Categoria(
    val id: String,
    val nome: String,
    val color: androidx.compose.ui.graphics.Color
)

val categorias = listOf(
    Categoria("doce", "Doce", DoceColor),
    Categoria("salgado", "Salgado", SalgadoColor),
    Categoria("agridoce", "Agridoce", AgridoceColor)
)

@Composable
fun CategoryChips(
    selectedCategoria: String?,
    onCategoriaSelected: (String?) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        FilterChip(
            selected = selectedCategoria == null,
            onClick = { onCategoriaSelected(null) },
            label = { Text("Todas") },
            colors = FilterChipDefaults.filterChipColors(
                selectedContainerColor = MaterialTheme.colorScheme.primary,
                selectedLabelColor = MaterialTheme.colorScheme.onPrimary
            )
        )
        
        categorias.forEach { categoria ->
            FilterChip(
                selected = selectedCategoria == categoria.id,
                onClick = { 
                    if (selectedCategoria == categoria.id) {
                        onCategoriaSelected(null)
                    } else {
                        onCategoriaSelected(categoria.id)
                    }
                },
                label = { Text(categoria.nome) },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = categoria.color,
                    selectedLabelColor = MaterialTheme.colorScheme.onSurface
                )
            )
        }
    }
}

