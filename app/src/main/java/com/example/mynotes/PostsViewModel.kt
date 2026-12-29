package com.example.mynotes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch


class PostsViewModel: ViewModel() {
    private val repository = PostRepository()

    private val _posts = MutableStateFlow<List<Post>>(emptyList())
    val posts: StateFlow<List<Post>> = _posts

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun fetchPosts(){
        viewModelScope.launch{
            _isLoading.value = true
            _error.value = null

            try {
                _posts.value = repository.getPosts()
            }catch (e: Exception){
                _error.value = e.message ?: "Something went Wrong"
            }finally {
                _isLoading.value = false
            }

        }
    }
}