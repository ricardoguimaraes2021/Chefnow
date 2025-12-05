package com.example.chefnow.data.model

import com.google.gson.annotations.SerializedName

data class Receita(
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
    val ingredientesBase: List<IngredientesBase>?
)

