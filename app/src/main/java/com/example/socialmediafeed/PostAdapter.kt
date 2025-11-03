package com.example.socialmediafeed

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.socialmediafeed.databinding.ItemPostBinding

class PostAdapter(
    private val posts: MutableList<Post>,
    private val onEditClick: (Post) -> Unit,
    private val onDeleteClick: (Post) -> Unit
) : RecyclerView.Adapter<PostViewHolder>() {

    // Inflate layout item dan buat ViewHolder
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val binding = ItemPostBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return PostViewHolder(binding)
    }

    // Bind data ke ViewHolder
    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val post = posts[position]
        holder.bind(post, onEditClick, onDeleteClick)
    }

    // Jumlah item dalam list
    override fun getItemCount(): Int = posts.size

    // Method untuk menambah post
    fun addPost(post: Post) {
        posts.add(0, post) // Tambah di posisi paling atas
        notifyItemInserted(0)
    }

    // Method untuk update post
    fun updatePost(position: Int, post: Post) {
        posts[position] = post
        notifyItemChanged(position)
    }

    // Method untuk delete post
    fun deletePost(position: Int) {
        posts.removeAt(position)
        notifyItemRemoved(position)
    }

    // Method untuk mendapatkan posisi post
    fun getPostPosition(post: Post): Int {
        return posts.indexOf(post)
    }
}