package com.example.chefnow.di

import com.example.chefnow.data.repository.ReceitasRepositoryImpl
import com.example.chefnow.domain.repository.ReceitasRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    
    @Binds
    @Singleton
    abstract fun bindReceitasRepository(
        impl: ReceitasRepositoryImpl
    ): ReceitasRepository
}

