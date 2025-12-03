package com.Uj.UjStore.di

import com.Uj.UjStore.data.ShoesRepository

object Injection {
    fun provideRepository(): ShoesRepository {
        return ShoesRepository.getInstance()
    }
}