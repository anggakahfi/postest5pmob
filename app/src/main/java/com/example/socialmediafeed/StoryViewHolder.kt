package com.example.socialmediafeed

import androidx.recyclerview.widget.RecyclerView
import com.example.socialmediafeed.databinding.ItemStoryBinding

class StoryViewHolder(val binding: ItemStoryBinding) : RecyclerView.ViewHolder(binding.root) {

    fun bind(story: Story, onClick: (Story) -> Unit) {
        binding.apply {
            tvStoryUsername.text = story.username
            ivStoryImage.setImageResource(story.userImage)

            // Ubah border jika story sudah dilihat
            if (story.hasNewStory) {
                viewStoryBorder.setBackgroundResource(R.drawable.story_border_gradient)
            } else {
                viewStoryBorder.setBackgroundResource(R.drawable.story_border_seen)
            }

            // Click listener
            root.setOnClickListener {
                onClick(story)
            }
        }
    }
}