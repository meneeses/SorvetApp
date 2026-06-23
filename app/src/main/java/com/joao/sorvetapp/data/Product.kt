package com.joao.sorvetapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products")
data class Product(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String = "",
    val category: String = "",
    val description: String = "",
    val priceSmall: Double = 0.0,
    val priceMedium: Double = 0.0,
    val priceLarge: Double = 0.0,
    val isAvailable: Boolean = true,
    val isFeatured: Boolean = false,
    val imageUri: String = ""
)
