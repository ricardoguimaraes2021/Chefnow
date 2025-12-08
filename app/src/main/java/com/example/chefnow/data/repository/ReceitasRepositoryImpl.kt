package com.example.chefnow.data.repository

import com.example.chefnow.data.remote.api.ReceitasApiService
import com.example.chefnow.data.remote.dto.toReceitasResult
import com.example.chefnow.domain.model.ReceitasResult
import com.example.chefnow.domain.repository.ReceitasRepository
import javax.inject.Inject

/**
 * Implementação do repositório de receitas.
 * Faz a conversão DTO → Domain Model internamente.
 */
class ReceitasRepositoryImpl @Inject constructor(
    private val api: ReceitasApiService
) : ReceitasRepository {
    
    override suspend fun getTodasReceitas(page: Int, limit: Int): ReceitasResult {
        val response = api.getTodasReceitas(page, limit)
        return response.toReceitasResult(page)
    }
    
    override suspend fun buscarPorDescricao(descricao: String, page: Int, limit: Int): ReceitasResult {
        val response = api.buscarPorDescricao(descricao, page, limit)
        return response.toReceitasResult(page)
    }
    
    override suspend fun buscarPorCategoria(categoria: String, page: Int, limit: Int): ReceitasResult {
        val response = api.buscarPorCategoria(categoria, page, limit)
        return response.toReceitasResult(page)
    }
}

