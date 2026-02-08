package com.example.imagecarousel

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import androidx.lifecycle.lifecycleScope
import androidx.viewpager2.widget.ViewPager2
import com.example.imagecarousel.databinding.ActivityMainBinding
import com.example.imagecarousel.model.factory.ImageViewModelFactory
import com.example.imagecarousel.model.repository.ImageRepositoryImpl
import com.example.imagecarousel.ui.ImagePagerAdapter
import com.example.imagecarousel.viewmodel.ImageViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val viewModel: ImageViewModel by viewModels {
        ImageViewModelFactory(ImageRepositoryImpl())
    }
    private lateinit var adapter: ImagePagerAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupViewPager()
        setupObservers()
        setupAutoScroll()
    }
    private fun setupViewPager() {
        adapter = ImagePagerAdapter { imageItem ->
            viewModel.toggleFavorite(imageItem.id)
            val msg = if (imageItem.isFavorite) "取消收藏" else "已收藏"
            Toast.makeText(this, "${imageItem.title} $msg", Toast.LENGTH_SHORT).show()
        }
        binding.viewPage.apply {
            adapter = this@MainActivity.adapter
            offscreenPageLimit = 3

            // 添加页面变化监听
            registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
                override fun onPageSelected(position: Int) {
                    super.onPageSelected(position)
                    viewModel.updateCurrentPosition(position)
                }
            })
        }
    }

    private fun setupObservers() {
        viewModel.images.observe(this) { images ->
            adapter.submitList(images)
        }
        viewModel.isLoading.observe(this) { isLoading ->
            binding.progressBar.isVisible = isLoading
        }
        viewModel.currentPosition.observe(this) { currentPosition ->
            binding.positionTextView.text = "${currentPosition+1}/${adapter.itemCount}"
        }
    }

    private fun setupAutoScroll() {
        lifecycleScope.launch {
            while (true) {
                delay(3000) // 3秒自动切换
                if (adapter.itemCount > 0) {
                    val current = binding.viewPage.currentItem
                    val next = (current + 1) % adapter.itemCount
                    binding.viewPage.setCurrentItem(next, true)
                }
            }
        }
    }
}