package com.example.chefnow.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.chefnow.domain.model.Receita
import com.example.chefnow.domain.usecase.GetReceitasUseCase
import com.example.chefnow.domain.usecase.SearchReceitasUseCase
import com.example.chefnow.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

/**
 * Estado da UI para o ecrã de receitas.
 */
data class ReceitasUiState(
    val receitas: List<Receita> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val searchQuery: String = "",
    val currentPage: Int = 1,
    val hasNextPage: Boolean = false,
    val hasPreviousPage: Boolean = false
)

/**
 * ViewModel para gestão de receitas.
 * Injeta Use Cases, nunca repositórios diretamente.
 */
@HiltViewModel
class ReceitasViewModel @Inject constructor(
    private val getReceitasUseCase: GetReceitasUseCase,
    private val searchReceitasUseCase: SearchReceitasUseCase
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(ReceitasUiState())
    val uiState: StateFlow<ReceitasUiState> = _uiState.asStateFlow()
    
    private val _selectedReceita = MutableStateFlow<Receita?>(null)
    val selectedReceita: StateFlow<Receita?> = _selectedReceita.asStateFlow()
    
    // Cache para filtragem local
    private var allReceitas: List<Receita> = emptyList()
    
    init {
        carregarReceitas()
    }
    
    fun carregarReceitas(page: Int = 1) {
        getReceitasUseCase(page = page)
            .onEach { result ->
                _uiState.value = when (result) {
                    is Resource.Loading -> _uiState.value.copy(
                        isLoading = true,
                        errorMessage = null
                    )
                    is Resource.Success -> {
                        val data = result.data!!
                        allReceitas = data.receitas
                        ReceitasUiState(
                            receitas = data.receitas,
                            isLoading = false,
                            currentPage = data.currentPage,
                            hasNextPage = data.hasNextPage,
                            hasPreviousPage = data.hasPreviousPage,
                            searchQuery = ""
                        )
                    }
                    is Resource.Error -> _uiState.value.copy(
                        isLoading = false,
                        errorMessage = result.message
                    )
                }
            }
            .launchIn(viewModelScope)
    }
    
    fun buscarReceitas(query: String, page: Int = 1) {
        if (query.isBlank()) {
            _uiState.value = _uiState.value.copy(
                receitas = allReceitas,
                searchQuery = ""
            )
            return
        }
        
        searchReceitasUseCase(query = query, page = page)
            .onEach { result ->
                _uiState.value = when (result) {
                    is Resource.Loading -> _uiState.value.copy(
                        isLoading = true,
                        errorMessage = null,
                        searchQuery = query
                    )
                    is Resource.Success -> {
                        val data = result.data!!
                        ReceitasUiState(
                            receitas = data.receitas,
                            isLoading = false,
                            currentPage = data.currentPage,
                            hasNextPage = data.hasNextPage,
                            hasPreviousPage = data.hasPreviousPage,
                            searchQuery = query
                        )
                    }
                    is Resource.Error -> {
                        // Se a pesquisa API falhar, tenta filtragem local
                        val filteredReceitas = allReceitas.filter { receita ->
                            receita.nome.contains(query, ignoreCase = true) ||
                            receita.ingredientes.contains(query, ignoreCase = true) ||
                            receita.tipo.contains(query, ignoreCase = true)
                        }
                        ReceitasUiState(
                            receitas = filteredReceitas,
                            isLoading = false,
                            searchQuery = query
                        )
                    }
                }
            }
            .launchIn(viewModelScope)
    }
    
    fun selecionarReceita(receita: Receita) {
        _selectedReceita.value = receita
    }
    
    fun limparSelecao() {
        _selectedReceita.value = null
    }
    
    fun atualizarSearchQuery(query: String) {
        _uiState.value = _uiState.value.copy(searchQuery = query)
        
        // Filtragem local enquanto o utilizador escreve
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
        _uiState.value = _uiState.value.copy(
            searchQuery = "",
            receitas = allReceitas
        )
    }
}
