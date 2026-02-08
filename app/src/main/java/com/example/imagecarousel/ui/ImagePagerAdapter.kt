package com.example.imagecarousel.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.imagecarousel.databinding.ItemImageBinding
import com.example.imagecarousel.model.data.ImageItem

class ImagePagerAdapter(
    private val onFavoriteClick: (ImageItem) -> Unit
): RecyclerView.Adapter<ImagePagerAdapter.ImageViewHolder>() {
    private var imageList = listOf<ImageItem>()
    fun submitList(list: List<ImageItem>) {
        imageList = list
        notifyDataSetChanged()
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ImageViewHolder {
        val binding = ItemImageBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return ImageViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ImageViewHolder, position: Int) {
        holder.bind(imageList[position])
    }

    override fun getItemCount(): Int {
        return imageList.size
    }
    inner class ImageViewHolder(
        private val binding: ItemImageBinding
    ): RecyclerView.ViewHolder(binding.root){
        fun bind(item: ImageItem) {
            binding.apply {
                imageView.load(item.imageUrl) {
                    crossfade(true)
                    placeholder(android.R.color.darker_gray)
                }
                titleTextView.text = item.title
                // 显示位置
                positionTextView.text = "${adapterPosition + 1}/${imageList.size}"
                // 设置收藏状态
                favoriteButton.isSelected = item.isFavorite
                favoriteButton.setOnClickListener {
                    onFavoriteClick(item)
                }
            }
        }
    }
}