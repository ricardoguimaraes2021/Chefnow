package com.example.chefnow.data.repository

import com.example.chefnow.data.model.Receita
import com.example.chefnow.data.model.ReceitaResponse
import com.example.chefnow.data.network.ApiService

class ReceitasRepository(
    private val apiService: ApiService = ApiService.getInstance()
) {
    
    suspend fun getTodasReceitas(
        page: Int = 1,
        limit: Int = 10
    ): Result<ReceitaResponse> {
        return apiService.getTodasReceitas(page, limit)
    }
    
    suspend fun buscarPorDescricao(
        descricao: String,
        page: Int = 1,
        limit: Int = 10
    ): Result<ReceitaResponse> {
        return apiService.buscarPorDescricao(descricao, page, limit)
    }
    
    suspend fun buscarPorCategoria(
        categoria: String,
        page: Int = 1,
        limit: Int = 10
    ): Result<ReceitaResponse> {
        return apiService.buscarPorCategoria(categoria, page, limit)
    }
    
    suspend fun buscarReceitas(
        query: String,
        page: Int = 1,
        limit: Int = 10
    ): Result<ReceitaResponse> {
        // Verifica se a query é uma categoria válida
        val categoriasValidas = listOf("doce", "salgado", "agridoce")
        
        return if (categoriasValidas.contains(query.lowercase())) {
            buscarPorCategoria(query, page, limit)
        } else {
            buscarPorDescricao(query, page, limit)
        }
    }
    
    companion object {
        @Volatile
        private var INSTANCE: ReceitasRepository? = null
        
        fun getInstance(): ReceitasRepository {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: ReceitasRepository().also { INSTANCE = it }
            }
        }
    }
}

