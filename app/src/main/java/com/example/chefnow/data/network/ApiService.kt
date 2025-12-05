package com.example.chefnow.data.network

import com.example.chefnow.data.model.ReceitaResponse
import com.google.gson.Gson
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.logging.HttpLoggingInterceptor
import java.util.concurrent.TimeUnit

class ApiService {
    
    private val gson = Gson()
    
    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }
    
    private val client = OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS)
        .build()
    
    suspend fun getTodasReceitas(
        page: Int = ApiConstants.DEFAULT_PAGE,
        limit: Int = ApiConstants.DEFAULT_LIMIT
    ): Result<ReceitaResponse> = withContext(Dispatchers.IO) {
        try {
            val url = buildString {
                append(ApiConstants.BASE_URL)
                append(ApiConstants.RECEITAS_TODAS)
                append("?${ApiConstants.PARAM_PAGE}=$page")
                append("&${ApiConstants.PARAM_LIMIT}=$limit")
            }
            
            val request = Request.Builder()
                .url(url)
                .get()
                .build()
            
            val response = client.newCall(request).execute()
            
            if (response.isSuccessful) {
                val body = response.body?.string()
                if (body != null) {
                    val receitaResponse = gson.fromJson(body, ReceitaResponse::class.java)
                    Result.success(receitaResponse)
                } else {
                    Result.failure(Exception("Resposta vazia"))
                }
            } else {
                Result.failure(Exception("Erro: ${response.code} - ${response.message}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun buscarPorDescricao(
        descricao: String,
        page: Int = ApiConstants.DEFAULT_PAGE,
        limit: Int = ApiConstants.DEFAULT_LIMIT
    ): Result<ReceitaResponse> = withContext(Dispatchers.IO) {
        try {
            val url = buildString {
                append(ApiConstants.BASE_URL)
                append(ApiConstants.RECEITAS_DESCRICAO)
                append("?${ApiConstants.PARAM_DESCRICAO}=${java.net.URLEncoder.encode(descricao, "UTF-8")}")
                append("&${ApiConstants.PARAM_PAGE}=$page")
                append("&${ApiConstants.PARAM_LIMIT}=$limit")
            }
            
            val request = Request.Builder()
                .url(url)
                .get()
                .build()
            
            val response = client.newCall(request).execute()
            
            if (response.isSuccessful) {
                val body = response.body?.string()
                if (body != null) {
                    val receitaResponse = gson.fromJson(body, ReceitaResponse::class.java)
                    Result.success(receitaResponse)
                } else {
                    Result.failure(Exception("Resposta vazia"))
                }
            } else {
                Result.failure(Exception("Erro: ${response.code} - ${response.message}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun buscarPorCategoria(
        categoria: String,
        page: Int = ApiConstants.DEFAULT_PAGE,
        limit: Int = ApiConstants.DEFAULT_LIMIT
    ): Result<ReceitaResponse> = withContext(Dispatchers.IO) {
        try {
            val url = buildString {
                append(ApiConstants.BASE_URL)
                append(ApiConstants.RECEITAS_CATEGORIA)
                append("?${ApiConstants.PARAM_CATEGORIA}=${java.net.URLEncoder.encode(categoria, "UTF-8")}")
                append("&${ApiConstants.PARAM_PAGE}=$page")
                append("&${ApiConstants.PARAM_LIMIT}=$limit")
            }
            
            val request = Request.Builder()
                .url(url)
                .get()
                .build()
            
            val response = client.newCall(request).execute()
            
            if (response.isSuccessful) {
                val body = response.body?.string()
                if (body != null) {
                    val receitaResponse = gson.fromJson(body, ReceitaResponse::class.java)
                    Result.success(receitaResponse)
                } else {
                    Result.failure(Exception("Resposta vazia"))
                }
            } else {
                Result.failure(Exception("Erro: ${response.code} - ${response.message}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    companion object {
        @Volatile
        private var INSTANCE: ApiService? = null
        
        fun getInstance(): ApiService {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: ApiService().also { INSTANCE = it }
            }
        }
    }
}

