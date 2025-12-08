package com.example.chefnow.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.chefnow.domain.model.Receita
import com.example.chefnow.ui.components.EmptyView
import com.example.chefnow.ui.components.ErrorView
import com.example.chefnow.ui.components.ImageCarousel
import com.example.chefnow.ui.components.LoadingView
import com.example.chefnow.ui.components.ReceitaCard
import com.example.chefnow.ui.components.SearchBar
import com.example.chefnow.ui.viewmodel.ReceitasViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReceitasScreen(
    viewModel: ReceitasViewModel,
    onReceitaClick: (Receita) -> Unit,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()
    var searchQuery by remember { mutableStateOf("") }
    
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "ChefNow",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Receitas saudáveis",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.8f)
                        )
                    }
                },
                navigationIcon = {
                    Icon(
                        imageVector = Icons.Default.Restaurant,
                        contentDescription = "Logo",
                        modifier = Modifier.padding(start = 12.dp),
                        tint = MaterialTheme.colorScheme.onPrimary
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(MaterialTheme.colorScheme.background)
        ) {
            when {
                uiState.isLoading && uiState.receitas.isEmpty() -> {
                    LoadingView()
                }
                uiState.errorMessage != null && uiState.receitas.isEmpty() -> {
                    ErrorView(
                        message = uiState.errorMessage ?: "Erro desconhecido",
                        onRetry = { viewModel.carregarReceitas() }
                    )
                }
                else -> {
                    ReceitasContent(
                        receitas = uiState.receitas,
                        searchQuery = searchQuery,
                        isLoading = uiState.isLoading,
                        onSearchQueryChange = { query ->
                            searchQuery = query
                            viewModel.atualizarSearchQuery(query)
                        },
                        onSearch = {
                            viewModel.buscarReceitas(searchQuery)
                        },
                        onReceitaClick = onReceitaClick
                    )
                }
            }
        }
    }
}

@Composable
private fun ReceitasContent(
    receitas: List<Receita>,
    searchQuery: String,
    isLoading: Boolean,
    onSearchQueryChange: (String) -> Unit,
    onSearch: () -> Unit,
    onReceitaClick: (Receita) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 16.dp)
    ) {
        // Search bar
        item {
            SearchBar(
                query = searchQuery,
                onQueryChange = onSearchQueryChange,
                onSearch = onSearch,
                placeholder = "Pesquisar receitas (ex: chocolate, frango...)"
            )
        }
        
        // Carousel (only show when not searching and have recipes)
        if (searchQuery.isEmpty() && receitas.isNotEmpty()) {
            item {
                Spacer(modifier = Modifier.height(8.dp))
                ImageCarousel(
                    receitas = receitas.take(5),
                    onReceitaClick = onReceitaClick
                )
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
        
        // Section title
        item {
            Text(
                text = if (searchQuery.isNotEmpty()) "Resultados da pesquisa" else "Todas as Receitas",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )
        }
        
        // Loading indicator
        if (isLoading) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(100.dp),
                    contentAlignment = Alignment.Center
                ) {
                    LoadingView(message = "A atualizar...")
                }
            }
        }
        
        // Empty state
        if (receitas.isEmpty() && !isLoading) {
            item {
                EmptyView(
                    message = if (searchQuery.isNotEmpty()) 
                        "Nenhuma receita encontrada para \"$searchQuery\"" 
                    else 
                        "Nenhuma receita disponível"
                )
            }
        }
        
        // Recipe cards
        items(
            items = receitas,
            key = { it.id }
        ) { receita ->
            ReceitaCard(
                receita = receita,
                onClick = { onReceitaClick(receita) },
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )
        }
    }
}
