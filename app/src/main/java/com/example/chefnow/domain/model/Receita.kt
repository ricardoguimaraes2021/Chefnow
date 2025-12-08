package com.example.chefnow.domain.model

/**
 * Modelo de domínio para uma receita.
 * Kotlin puro - sem anotações de framework.
 */
data class Receita(
    val id: Int,
    val nome: String,
    val ingredientes: String,
    val modoPreparo: String,
    val linkImagem: String?,
    val tipo: String,
    val ingredientesBase: List<IngredienteBase>
)

/**
 * Modelo de domínio para ingredientes base.
 */
data class IngredienteBase(
    val id: Int,
    val nomesIngrediente: List<String>
)

/**
 * Modelo para resultado paginado de receitas.
 */
data class ReceitasResult(
    val receitas: List<Receita>,
    val currentPage: Int,
    val totalPages: Int,
    val hasNextPage: Boolean,
    val hasPreviousPage: Boolean
)

