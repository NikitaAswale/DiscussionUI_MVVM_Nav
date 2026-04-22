package com.example.discussion_mvvm

import org.w3c.dom.Comment
import retrofit2.http.GET

interface APIService {

    @GET("posts/comments")
    suspend fun getComments(): List<comments>
}