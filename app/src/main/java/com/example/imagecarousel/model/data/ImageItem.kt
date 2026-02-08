package com.example.imagecarousel.model.data

data class ImageItem(
    val id: Int,
    val imageUrl: String,
    val title: String,
    var isFavorite: Boolean = false
)