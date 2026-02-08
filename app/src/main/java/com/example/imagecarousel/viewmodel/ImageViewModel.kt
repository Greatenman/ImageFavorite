package com.example.imagecarousel.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.imagecarousel.model.data.ImageItem
import com.example.imagecarousel.model.repository.ImageRepository
import com.example.imagecarousel.model.repository.ImageRepositoryImpl
import kotlinx.coroutines.launch

class ImageViewModel(repository1: ImageRepository) : ViewModel() {
    private val repository = ImageRepositoryImpl()
    private val _images = MutableLiveData<List<ImageItem>>()
    val images: LiveData<List<ImageItem>> = _images

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _currentPosition = MutableLiveData<Int>()
    val currentPosition: LiveData<Int> = _currentPosition

    init {
        loadImages()
        _currentPosition.value = 0
    }

    private fun loadImages() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                _images.value = repository.getImages()
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun toggleFavorite(imageId: Int) {
        viewModelScope.launch {
            val newFavoriteStatus = repository.toggleFavorite(imageId)
            updateImageFavoriteStatus(imageId, newFavoriteStatus)
        }
    }

    fun updateCurrentPosition(position: Int) {
        _currentPosition.value = position
    }

    fun updateImageFavoriteStatus(imageId: Int, isFavorite: Boolean) {
        val currentList = _images.value ?: return
        _images.value = currentList.map { item ->
            if (item.id == imageId) {
                item.copy(isFavorite = isFavorite)
            } else {
                item
            }
        }
    }
}