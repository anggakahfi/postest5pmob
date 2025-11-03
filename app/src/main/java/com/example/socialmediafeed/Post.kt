package com.example.socialmediafeed

data class Post(
    val id: Int,
    val username: String,
    val userAvatar: Int,
    val postImage: Int,
    val caption: String,
    val timestamp: String
)