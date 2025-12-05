package com.example.chefnow.data.network

object ApiConstants {
    const val BASE_URL = "https://api-receitas-pi.vercel.app"
    
    // Endpoints
    const val RECEITAS_TODAS = "/receitas/todas"
    const val RECEITAS_DESCRICAO = "/receitas/descricao"
    const val RECEITAS_CATEGORIA = "/receitas/categoria"
    
    // Query params
    const val PARAM_PAGE = "page"
    const val PARAM_LIMIT = "limit"
    const val PARAM_DESCRICAO = "descricao"
    const val PARAM_CATEGORIA = "categoria"
    
    // Defaults
    const val DEFAULT_PAGE = 1
    const val DEFAULT_LIMIT = 10
}

