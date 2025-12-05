package com.example.chefnow.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.chefnow.data.model.Receita
import com.example.chefnow.data.repository.ReceitasRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class UiState<out T> {
    data object Loading : UiState<Nothing>()
    data class Success<T>(val data: T) : UiState<T>()
    data class Error(val message: String) : UiState<Nothing>()
    data object Empty : UiState<Nothing>()
}

data class ReceitasUiState(
    val receitas: List<Receita> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val searchQuery: String = "",
    val currentPage: Int = 1,
    val hasNextPage: Boolean = false,
    val hasPreviousPage: Boolean = false
)

class ReceitasViewModel(
    private val repository: ReceitasRepository = ReceitasRepository.getInstance()
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(ReceitasUiState())
    val uiState: StateFlow<ReceitasUiState> = _uiState.asStateFlow()
    
    private val _selectedReceita = MutableStateFlow<Receita?>(null)
    val selectedReceita: StateFlow<Receita?> = _selectedReceita.asStateFlow()
    
    // Cache all recipes for local filtering
    private var allReceitas: List<Receita> = emptyList()
    
    init {
        carregarReceitas()
    }
    
    fun carregarReceitas(page: Int = 1) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            val result = repository.getTodasReceitas(page = page, limit = 10)
            
            result.fold(
                onSuccess = { response ->
                    val receitas = response.receitas
                    allReceitas = receitas
                    val meta = response.meta
                    _uiState.value = ReceitasUiState(
                        receitas = receitas,
                        isLoading = false,
                        currentPage = meta?.actualPage ?: page,
                        hasNextPage = meta?.hasNextPage ?: false,
                        hasPreviousPage = meta?.hasPreviousPage ?: false,
                        searchQuery = ""
                    )
                },
                onFailure = { exception ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = exception.message ?: "Erro ao carregar receitas"
                    )
                }
            )
        }
    }
    
    fun buscarReceitas(query: String, page: Int = 1) {
        if (query.isBlank()) {
            // If search is empty, show all recipes
            _uiState.value = _uiState.value.copy(
                receitas = allReceitas,
                searchQuery = ""
            )
            return
        }
        
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                error = null,
                searchQuery = query
            )
            
            val result = repository.buscarPorDescricao(descricao = query, page = page, limit = 10)
            
            result.fold(
                onSuccess = { response ->
                    val receitas = response.receitas
                    val meta = response.meta
                    _uiState.value = ReceitasUiState(
                        receitas = receitas,
                        isLoading = false,
                        currentPage = meta?.actualPage ?: page,
                        hasNextPage = meta?.hasNextPage ?: false,
                        hasPreviousPage = meta?.hasPreviousPage ?: false,
                        searchQuery = query
                    )
                },
                onFailure = { exception ->
                    // If API search fails, try local filtering
                    val filteredReceitas = allReceitas.filter { receita ->
                        receita.nome.contains(query, ignoreCase = true) ||
                        receita.ingredientes.contains(query, ignoreCase = true) ||
                        receita.tipo.contains(query, ignoreCase = true)
                    }
                    _uiState.value = ReceitasUiState(
                        receitas = filteredReceitas,
                        isLoading = false,
                        searchQuery = query
                    )
                }
            )
        }
    }
    
    fun selecionarReceita(receita: Receita) {
        _selectedReceita.value = receita
    }
    
    fun limparSelecao() {
        _selectedReceita.value = null
    }
    
    fun atualizarSearchQuery(query: String) {
        _uiState.value = _uiState.value.copy(searchQuery = query)
        
        // Local filtering as user types
        if (query.isBlank()) {
            _uiState.value = _uiState.value.copy(receitas = allReceitas)
        } else {
            val filteredReceitas = allReceitas.filter { receita ->
                receita.nome.contains(query, ignoreCase = true) ||
                receita.ingredientes.contains(query, ignoreCase = true) ||
                receita.tipo.contains(query, ignoreCase = true)
            }
            _uiState.value = _uiState.value.copy(receitas = filteredReceitas)
        }
    }
    
    fun limparFiltros() {
        _uiState.value = _uiState.value.copy(searchQuery = "")
        _uiState.value = _uiState.value.copy(receitas = allReceitas)
    }
}
