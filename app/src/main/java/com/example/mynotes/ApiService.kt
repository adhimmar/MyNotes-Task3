package com.example.mynotes

import retrofit2.http.GET

interface ApiService {
    @GET("posts")
    suspend fun getPosts(): PostResponse
}