package com.example.mynotes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class PostsViewModelFactory: ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if(modelClass.isAssignableFrom(PostsViewModel::class.java)){
            @Suppress("UNCHECKED_CAST")
            return PostsViewModel() as T
        }
        throw IllegalArgumentException("Unknown ViewModel Class")
    }
}