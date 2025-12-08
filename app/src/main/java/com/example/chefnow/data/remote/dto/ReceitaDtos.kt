package com.example.chefnow.data.remote.dto

import com.example.chefnow.domain.model.IngredienteBase
import com.example.chefnow.domain.model.Receita
import com.example.chefnow.domain.model.ReceitasResult
import com.google.gson.annotations.SerializedName

/**
 * DTO para a resposta da API de receitas.
 * Contém anotações de serialização - nunca sai da camada Data.
 */
data class ReceitaResponseDto(
    @SerializedName("items")
    val items: List<ReceitaDto>? = null,
    
    @SerializedName("data")
    val data: List<ReceitaDto>? = null,
    
    @SerializedName("meta")
    val meta: PaginationMetaDto? = null
) {
    val receitas: List<ReceitaDto>
        get() = items ?: data ?: emptyList()
}

/**
 * DTO para uma receita individual.
 */
data class ReceitaDto(
    @SerializedName("id")
    val id: Int,
    
    @SerializedName("receita")
    val nome: String,
    
    @SerializedName("ingredientes")
    val ingredientes: String,
    
    @SerializedName("modo_preparo")
    val modoPreparo: String,
    
    @SerializedName("link_imagem")
    val linkImagem: String?,
    
    @SerializedName("tipo")
    val tipo: String,
    
    @SerializedName("created_at")
    val createdAt: String,
    
    @SerializedName("IngredientesBase")
    val ingredientesBase: List<IngredientesBaseDto>?
)

/**
 * DTO para ingredientes base.
 */
data class IngredientesBaseDto(
    @SerializedName("id")
    val id: Int,
    
    @SerializedName("nomesIngrediente")
    val nomesIngrediente: List<String>,
    
    @SerializedName("receita_id")
    val receitaId: Int,
    
    @SerializedName("created_at")
    val createdAt: String
)

/**
 * DTO para metadados de paginação.
 */
data class PaginationMetaDto(
    @SerializedName("itemCount")
    val itemCount: Int = 0,
    
    @SerializedName("totalItems")
    val totalItems: Int = 0,
    
    @SerializedName("itemsPerPage")
    val itemsPerPage: Int = 10,
    
    @SerializedName("totalPages")
    val totalPages: Int = 1,
    
    @SerializedName("currentPage")
    val currentPage: Int = 1,
    
    @SerializedName("page")
    val page: Int? = null,
    
    @SerializedName("limit")
    val limit: Int? = null,
    
    @SerializedName("pageCount")
    val pageCount: Int? = null
) {
    val hasNextPage: Boolean
        get() = (page ?: currentPage) < (pageCount ?: totalPages)
    
    val hasPreviousPage: Boolean
        get() = (page ?: currentPage) > 1
    
    val actualPage: Int
        get() = page ?: currentPage
    
    val actualTotalPages: Int
        get() = pageCount ?: totalPages
}

// ========================
// MAPPERS (DTO → Domain)
// ========================

/**
 * Converte IngredientesBaseDto para IngredienteBase (Domain).
 */
fun IngredientesBaseDto.toIngredienteBase(): IngredienteBase {
    return IngredienteBase(
        id = id,
        nomesIngrediente = nomesIngrediente
    )
}

/**
 * Converte ReceitaDto para Receita (Domain).
 */
fun ReceitaDto.toReceita(): Receita {
    return Receita(
        id = id,
        nome = nome,
        ingredientes = ingredientes,
        modoPreparo = modoPreparo,
        linkImagem = linkImagem,
        tipo = tipo,
        ingredientesBase = ingredientesBase?.map { it.toIngredienteBase() } ?: emptyList()
    )
}

/**
 * Converte ReceitaResponseDto para ReceitasResult (Domain).
 */
fun ReceitaResponseDto.toReceitasResult(requestedPage: Int): ReceitasResult {
    return ReceitasResult(
        receitas = receitas.map { it.toReceita() },
        currentPage = meta?.actualPage ?: requestedPage,
        totalPages = meta?.actualTotalPages ?: 1,
        hasNextPage = meta?.hasNextPage ?: false,
        hasPreviousPage = meta?.hasPreviousPage ?: false
    )
}

