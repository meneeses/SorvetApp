package com.joao.sorvetapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.joao.sorvetapp.data.Product
import com.joao.sorvetapp.data.ProductDao
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ProductViewModel(private val dao: ProductDao) : ViewModel() {

    val allProducts: StateFlow<List<Product>> = dao.getAllProducts()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000L),
            initialValue = emptyList()
        )

    val featuredProducts: StateFlow<List<Product>> = dao.getFeaturedProducts()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000L),
            initialValue = emptyList()
        )

    fun insert(product: Product) {
        viewModelScope.launch {
            dao.insert(product)
        }
    }

    fun update(product: Product) {
        viewModelScope.launch {
            dao.update(product)
        }
    }

    fun delete(product: Product) {
        viewModelScope.launch {
            dao.delete(product)
        }
    }

    fun getById(id: Int): Flow<Product?> = dao.getById(id)
}
