package com.example.myapplication.data.injection

import com.example.myapplication.data.datasource.AuthDataSource
import com.example.myapplication.data.datasource.AuthRemoteDataSource
import com.example.myapplication.data.datasource.StorageDataSource
import com.example.myapplication.data.datasource.StorageRemoteDataSource
import com.example.myapplication.data.repository.AuthRepository
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.storage.FirebaseStorage
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

// ---------- Providers: objetos de Firebase ----------
@Module
@InstallIn(SingletonComponent::class)
object FirebaseProvidersModule {

    @Provides @Singleton
    fun provideFirebaseAuth(): FirebaseAuth = FirebaseAuth.getInstance()

    @Provides @Singleton
    fun provideFirebaseStorage(): FirebaseStorage = FirebaseStorage.getInstance()
}

// ---------- Bindings: interfaz -> implementación ----------
@Module
@InstallIn(SingletonComponent::class)
abstract class DataSourceBindingsModule {

    @Binds @Singleton
    abstract fun bindAuthDataSource(impl: AuthRemoteDataSource): AuthDataSource

    @Binds @Singleton
    abstract fun bindStorageDataSource(impl: StorageRemoteDataSource): StorageDataSource
}

// ---------- Repositorios ----------
@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides @Singleton
    fun provideAuthRepository(
        authDataSource: AuthDataSource,
        storageDataSource: StorageDataSource
    ): AuthRepository = AuthRepository(authDataSource, storageDataSource)
}
