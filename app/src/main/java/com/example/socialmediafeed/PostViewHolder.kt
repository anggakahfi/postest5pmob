package com.example.socialmediafeed

import androidx.recyclerview.widget.RecyclerView
import com.example.socialmediafeed.databinding.ItemPostBinding

class PostViewHolder(val binding: ItemPostBinding) : RecyclerView.ViewHolder(binding.root) {

    fun bind(post: Post, onEditClick: (Post) -> Unit, onDeleteClick: (Post) -> Unit) {
        binding.apply {
            tvUsername.text = post.username
            tvCaption.text = post.caption
            tvTimestamp.text = post.timestamp
            ivUserAvatar.setImageResource(post.userAvatar)
            ivPostImage.setImageResource(post.postImage)

            // Handle more options click
            ivMoreOptions.setOnClickListener {
                showOptionsMenu(post, onEditClick, onDeleteClick)
            }
        }
    }

    private fun showOptionsMenu(
        post: Post,
        onEditClick: (Post) -> Unit,
        onDeleteClick: (Post) -> Unit
    ) {
        val popupMenu = android.widget.PopupMenu(binding.root.context, binding.ivMoreOptions)
        popupMenu.inflate(R.menu.post_options_menu)

        popupMenu.setOnMenuItemClickListener { menuItem ->
            when (menuItem.itemId) {
                R.id.action_edit -> {
                    onEditClick(post)
                    true
                }
                R.id.action_delete -> {
                    onDeleteClick(post)
                    true
                }
                else -> false
            }
        }

        popupMenu.show()
    }
}