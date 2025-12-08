package com.example.chefnow.data.remote.api

import com.example.chefnow.data.remote.dto.ReceitaResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

/**
 * Interface Retrofit para a API de receitas.
 */
interface ReceitasApiService {
    
    @GET("receitas/todas")
    suspend fun getTodasReceitas(
        @Query("page") page: Int,
        @Query("limit") limit: Int
    ): ReceitaResponseDto
    
    @GET("receitas/descricao")
    suspend fun buscarPorDescricao(
        @Query("descricao") descricao: String,
        @Query("page") page: Int,
        @Query("limit") limit: Int
    ): ReceitaResponseDto
    
    @GET("receitas/categoria")
    suspend fun buscarPorCategoria(
        @Query("categoria") categoria: String,
        @Query("page") page: Int,
        @Query("limit") limit: Int
    ): ReceitaResponseDto
}

