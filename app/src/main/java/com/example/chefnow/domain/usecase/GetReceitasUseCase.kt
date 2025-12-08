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
 * Use Case para obter todas as receitas.
 */
class GetReceitasUseCase @Inject constructor(
    private val repository: ReceitasRepository
) {
    operator fun invoke(
        page: Int = Constants.DEFAULT_PAGE,
        limit: Int = Constants.DEFAULT_LIMIT
    ): Flow<Resource<ReceitasResult>> = flow {
        emit(Resource.Loading())
        try {
            val result = repository.getTodasReceitas(page, limit)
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

