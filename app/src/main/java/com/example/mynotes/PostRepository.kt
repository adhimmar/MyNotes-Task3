package com.example.mynotes

class PostRepository {
    suspend fun getPosts(): List<Post>{
        return RetrofitInstance.api.getPosts().posts
    }
}