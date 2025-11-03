package com.example.socialmediafeed

data class Story(
    val id: Int,
    val username: String,
    val userImage: Int,
    val hasNewStory: Boolean = true
)