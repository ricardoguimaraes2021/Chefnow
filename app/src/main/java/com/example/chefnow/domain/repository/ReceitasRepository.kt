package com.example.chefnow.domain.repository

import com.example.chefnow.domain.model.ReceitasResult

/**
 * Interface do repositório de receitas.
 * Definida no Domain Layer - usa apenas tipos de domínio.
 */
interface ReceitasRepository {
    
    /**
     * Obtém todas as receitas com paginação.
     */
    suspend fun getTodasReceitas(page: Int, limit: Int): ReceitasResult
    
    /**
     * Pesquisa receitas por descrição/nome.
     */
    suspend fun buscarPorDescricao(descricao: String, page: Int, limit: Int): ReceitasResult
    
    /**
     * Pesquisa receitas por categoria (doce, salgado, agridoce).
     */
    suspend fun buscarPorCategoria(categoria: String, page: Int, limit: Int): ReceitasResult
}

