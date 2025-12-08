package com.example.chefnow.util

/**
 * Wrapper class para comunicação entre camadas.
 * Representa os três estados possíveis de uma operação assíncrona.
 */
sealed class Resource<T>(val data: T? = null, val message: String? = null) {
    class Success<T>(data: T) : Resource<T>(data)
    class Error<T>(message: String, data: T? = null) : Resource<T>(data, message)
    class Loading<T>(data: T? = null) : Resource<T>(data)
}

