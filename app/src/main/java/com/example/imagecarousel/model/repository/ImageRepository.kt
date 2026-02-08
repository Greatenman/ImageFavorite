package com.example.imagecarousel.model.repository

import com.example.imagecarousel.model.data.ImageItem

interface ImageRepository {
    suspend fun getImages(): List<ImageItem>
    suspend fun toggleFavorite(imageId: Int): Boolean
}

class ImageRepositoryImpl: ImageRepository {

    //推荐使用set保证每一个图片的编号唯一
    private val favoriteSet = mutableSetOf<Int>()
    private val mockImages = listOf(
        ImageItem(1, "https://picsum.photos/seed/1/800/600", "风景图 1"),
        ImageItem(2, "https://picsum.photos/seed/2/800/600", "风景图 2"),
        ImageItem(3, "https://picsum.photos/seed/3/800/600", "风景图 3"),
        ImageItem(4, "https://picsum.photos/seed/4/800/600", "风景图 4"),
        ImageItem(5, "https://picsum.photos/seed/5/800/600", "风景图 5")
    )

    override suspend fun getImages(): List<ImageItem> {
        kotlinx.coroutines.delay(500)
        return mockImages.map { it.copy(isFavorite = favoriteSet.contains(it.id)) }
    }

    // 切换喜爱状态，如果原来喜爱则remove并返回false
    override suspend fun toggleFavorite(imageId: Int): Boolean {
        return if (favoriteSet.contains(imageId)) {
            favoriteSet.remove(imageId)
            false
        } else {
            favoriteSet.add(imageId)
            true
        }
    }
}