package com.example.imagecarousel.utils

import android.view.View

class ViewExtensions {
    fun View.isVisible(): Boolean = visibility == View.VISIBLE

    fun View.setVisible(visible: Boolean) {
        visibility = if (visible) View.VISIBLE else View.GONE
    }

    fun View.isGone(): Boolean = visibility == View.GONE

    fun View.setGone(gone: Boolean) {
        visibility = if (gone) View.GONE else View.VISIBLE
    }
}