package com.example.app_store.model

data class AppItem(
    val id: Int,
    val name: String,
    val category: String,
    val rating: Double,
    val sizeMb: Int,
    val iconRes: Int = 0,
    val imageUrl: String? = null
)
