package com.example.chefnow.data.model

import com.google.gson.annotations.SerializedName

data class IngredientesBase(
    @SerializedName("id")
    val id: Int,
    
    @SerializedName("nomesIngrediente")
    val nomesIngrediente: List<String>,
    
    @SerializedName("receita_id")
    val receitaId: Int,
    
    @SerializedName("created_at")
    val createdAt: String
)

