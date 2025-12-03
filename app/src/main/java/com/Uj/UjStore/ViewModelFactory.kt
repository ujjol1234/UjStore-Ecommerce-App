package com.Uj.UjStore

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.Uj.UjStore.data.ShoesRepository
import com.Uj.UjStore.main.screen.cart.CartViewModel
import com.Uj.UjStore.main.screen.detail.DetailViewModel
import com.Uj.UjStore.main.screen.home.HomeViewModel

class ViewModelFactory(private val repository: ShoesRepository) :
    ViewModelProvider.NewInstanceFactory() {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(HomeViewModel::class.java)) {
            return HomeViewModel(repository) as T
        } else if (modelClass.isAssignableFrom(DetailViewModel::class.java)) {
            return DetailViewModel(repository) as T
        } else if (modelClass.isAssignableFrom(CartViewModel::class.java)) {
            return CartViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: " + modelClass.name)
    }
}