package com.example.chefnow.data.model

import com.google.gson.annotations.SerializedName

data class ReceitaResponse(
    @SerializedName("items")
    val items: List<Receita>? = null,
    
    @SerializedName("data")
    val data: List<Receita>? = null,
    
    @SerializedName("meta")
    val meta: PaginationMeta? = null
) {
    // API pode retornar "items" ou "data" dependendo do endpoint
    val receitas: List<Receita>
        get() = items ?: data ?: emptyList()
}

data class PaginationMeta(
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
    
    // Alguns endpoints podem usar estes campos alternativos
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
}
