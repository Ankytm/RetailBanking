package com.example.retailbanking.di

import com.example.retailbanking.data.repository.CustomerRepositoryImpl
import com.example.retailbanking.data.repository.MockAuthRepository
import com.example.retailbanking.domain.repository.AuthRepository
import com.example.retailbanking.domain.repository.CustomerRepository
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
    abstract fun bindCustomerRepository(impl: CustomerRepositoryImpl): CustomerRepository

    @Binds
    @Singleton
    abstract fun bindAuthRepository(impl: MockAuthRepository): AuthRepository

}
