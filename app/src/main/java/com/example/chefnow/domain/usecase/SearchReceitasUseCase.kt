package com.example.chefnow.domain.usecase

import com.example.chefnow.domain.model.ReceitasResult
import com.example.chefnow.domain.repository.ReceitasRepository
import com.example.chefnow.util.Constants
import com.example.chefnow.util.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

/**
 * Use Case para pesquisar receitas.
 * Determina automaticamente se a pesquisa é por categoria ou descrição.
 */
class SearchReceitasUseCase @Inject constructor(
    private val repository: ReceitasRepository
) {
    operator fun invoke(
        query: String,
        page: Int = Constants.DEFAULT_PAGE,
        limit: Int = Constants.DEFAULT_LIMIT
    ): Flow<Resource<ReceitasResult>> = flow {
        emit(Resource.Loading())
        try {
            val result = if (Constants.CATEGORIAS_VALIDAS.contains(query.lowercase())) {
                repository.buscarPorCategoria(query, page, limit)
            } else {
                repository.buscarPorDescricao(query, page, limit)
            }
            emit(Resource.Success(result))
        } catch (e: HttpException) {
            emit(Resource.Error("Erro de servidor: ${e.code()}"))
        } catch (e: IOException) {
            emit(Resource.Error("Verifique a sua ligação à internet"))
        } catch (e: Exception) {
            emit(Resource.Error(e.localizedMessage ?: "Erro desconhecido"))
        }
    }
}

