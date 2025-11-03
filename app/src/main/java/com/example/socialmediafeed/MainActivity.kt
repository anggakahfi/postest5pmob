package com.example.socialmediafeed

import android.os.Bundle
import android.view.LayoutInflater
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.socialmediafeed.databinding.ActivityMainBinding
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var postAdapter: PostAdapter
    private lateinit var storyAdapter: StoryAdapter
    private val postsList = mutableListOf<Post>()
    private val storiesList = mutableListOf<Story>()
    private var postIdCounter = 1
    private var storyIdCounter = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupStoriesRecyclerView()
        setupPostsRecyclerView()
        loadDummyStories()
        loadDummyData()
        setupFab()
    }

    private fun setupStoriesRecyclerView() {
        storyAdapter = StoryAdapter(
            stories = storiesList,
            onStoryClick = { story ->
                Toast.makeText(this, "Clicked: ${story.username}", Toast.LENGTH_SHORT).show()
                // Di sini Anda bisa menambahkan logic untuk menampilkan story
            }
        )

        binding.rvStories.apply {
            layoutManager = LinearLayoutManager(
                this@MainActivity,
                LinearLayoutManager.HORIZONTAL,
                false
            )
            adapter = storyAdapter
            setHasFixedSize(true)
        }
    }

    private fun setupPostsRecyclerView() {
        postAdapter = PostAdapter(
            posts = postsList,
            onEditClick = { post -> showEditDialog(post) },
            onDeleteClick = { post -> deletePost(post) }
        )

        binding.rvPosts.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = postAdapter
            setHasFixedSize(true)
        }
    }

    private fun loadDummyStories() {
        val dummyStories = listOf(
            Story(
                id = storyIdCounter++,
                username = "yahiko_pain",
                userImage = R.drawable.avatar_pain,
                hasNewStory = true
            ),
            Story(
                id = storyIdCounter++,
                username = "itachi_uchiha",
                userImage = R.drawable.avatar_itachi,
                hasNewStory = true
            ),
            Story(
                id = storyIdCounter++,
                username = "hoshigake_kisame",
                userImage = R.drawable.avatar_kisame,
                hasNewStory = true
            ),
            Story(
                id = storyIdCounter++,
                username = "konan02",
                userImage = R.drawable.avatar_konan,
                hasNewStory = false
            ),
            Story(
                id = storyIdCounter++,
                username = "obito_uchiha",
                userImage = R.drawable.avatar_obito,
                hasNewStory = true
            ),
            Story(
                id = storyIdCounter++,
                username = "Deidara",
                userImage = R.drawable.avatar_deidara,
                hasNewStory = false
            ),
            Story(
                id = storyIdCounter++,
                username = "Sasori",
                userImage = R.drawable.avatar_sasori,
                hasNewStory = true
            ),
            Story(
                id = storyIdCounter++,
                username = "Hidan",
                userImage = R.drawable.avatar_hidan,
                hasNewStory = true
            ),
            Story(
                id = storyIdCounter++,
                username = "Kakuzu",
                userImage = R.drawable.avatar_kakuzu,
                hasNewStory = false
            ),
            Story(
                id = storyIdCounter++,
                username = "Zetsu",
                userImage = R.drawable.avatar_zetsu,
                hasNewStory = true
            )
        )

        storiesList.addAll(dummyStories)
        storyAdapter.notifyDataSetChanged()
    }

    private fun loadDummyData() {
        val dummyPosts = listOf(
            Post(
                id = postIdCounter++,
                username = "Pain",
                userAvatar = R.drawable.avatar_pain,
                postImage = R.drawable.feed_pain,
                caption = "世界は真の痛みを理解するだろう",
                timestamp = "2 jam lalu"
            ),
            Post(
                id = postIdCounter++,
                username = "Itachi Uchiha",
                userAvatar = R.drawable.avatar_itachi,
                postImage = R.drawable.feed_itachi,
                caption = "自分自身を許し、自分の強みだけを認める人は失敗するでしょう。",
                timestamp = "5 jam lalu"
            ),
            Post(
                id = postIdCounter++,
                username = "Kisame",
                userAvatar = R.drawable.avatar_kisame,
                postImage = R.drawable.feed_kisame,
                caption = "この忍者の世界は嘘と欺瞞に満ちている",
                timestamp = "8 jam lalu"
            ),
            Post(
                id = postIdCounter++,
                username = "Konan",
                userAvatar = R.drawable.avatar_konan,
                postImage = R.drawable.feed_konan,
                caption = "弥彦さん、会いたいよ",
                timestamp = "12 jam lalu"
            ),
            Post(
                id = postIdCounter++,
                username = "Obito Uchiha",
                userAvatar = R.drawable.avatar_obito,
                postImage = R.drawable.feed_obito,
                caption = "バカにしないでね",
                timestamp = "1 hari lalu"
            )
        )

        postsList.addAll(dummyPosts)
        postAdapter.notifyDataSetChanged()
    }

    private fun setupFab() {
        binding.fabAddPost.setOnClickListener {
            showAddDialog()
        }
    }

    private fun showAddDialog() {
        val dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_add_post, null)
        val etUsername = dialogView.findViewById<EditText>(R.id.etUsername)
        val etCaption = dialogView.findViewById<EditText>(R.id.etCaption)

        AlertDialog.Builder(this)
            .setTitle("Tambah Post Baru")
            .setView(dialogView)
            .setPositiveButton("Simpan") { dialog, _ ->
                val username = etUsername.text.toString().trim()
                val caption = etCaption.text.toString().trim()

                if (username.isNotEmpty() && caption.isNotEmpty()) {
                    val newPost = Post(
                        id = postIdCounter++,
                        username = username,
                        userAvatar = getRandomAvatar(),
                        postImage = getRandomFeed(),
                        caption = caption,
                        timestamp = "Baru saja"
                    )
                    postAdapter.addPost(newPost)
                    binding.rvPosts.smoothScrollToPosition(0)

                    Snackbar.make(binding.root, "Post berhasil ditambahkan", Snackbar.LENGTH_SHORT).show()
                } else {
                    Snackbar.make(binding.root, "Username dan caption harus diisi", Snackbar.LENGTH_SHORT).show()
                }
                dialog.dismiss()
            }
            .setNegativeButton("Batal") { dialog, _ ->
                dialog.dismiss()
            }
            .show()
    }

    private fun showEditDialog(post: Post) {
        val dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_add_post, null)
        val etUsername = dialogView.findViewById<EditText>(R.id.etUsername)
        val etCaption = dialogView.findViewById<EditText>(R.id.etCaption)

        etUsername.setText(post.username)
        etCaption.setText(post.caption)

        AlertDialog.Builder(this)
            .setTitle("Edit Post")
            .setView(dialogView)
            .setPositiveButton("Simpan") { dialog, _ ->
                val username = etUsername.text.toString().trim()
                val caption = etCaption.text.toString().trim()

                if (username.isNotEmpty() && caption.isNotEmpty()) {
                    val position = postAdapter.getPostPosition(post)
                    val updatedPost = post.copy(
                        username = username,
                        caption = caption
                    )
                    postAdapter.updatePost(position, updatedPost)

                    Snackbar.make(binding.root, "Post berhasil diupdate", Snackbar.LENGTH_SHORT).show()
                } else {
                    Snackbar.make(binding.root, "Username dan caption harus diisi", Snackbar.LENGTH_SHORT).show()
                }
                dialog.dismiss()
            }
            .setNegativeButton("Batal") { dialog, _ ->
                dialog.dismiss()
            }
            .show()
    }

    private fun deletePost(post: Post) {
        AlertDialog.Builder(this)
            .setTitle("Hapus Post")
            .setMessage("Apakah Anda yakin ingin menghapus post ini?")
            .setPositiveButton("Hapus") { dialog, _ ->
                val position = postAdapter.getPostPosition(post)
                postAdapter.deletePost(position)

                Snackbar.make(binding.root, "Post berhasil dihapus", Snackbar.LENGTH_SHORT)
                    .setAction("UNDO") {
                        postAdapter.addPost(post)
                    }
                    .show()

                dialog.dismiss()
            }
            .setNegativeButton("Batal") { dialog, _ ->
                dialog.dismiss()
            }
            .show()
    }

    // Method untuk mendapatkan avatar random
    private fun getRandomAvatar(): Int {
        val avatars = listOf(
            R.drawable.avatar_pain,
            R.drawable.avatar_itachi,
            R.drawable.avatar_kisame,
            R.drawable.avatar_konan,
            R.drawable.avatar_obito,
            R.drawable.avatar_deidara,
            R.drawable.avatar_sasori,
            R.drawable.avatar_hidan,
            R.drawable.avatar_kakuzu,
            R.drawable.avatar_zetsu
        )
        return avatars.random()
    }

    // Method untuk mendapatkan feed image random
    private fun getRandomFeed(): Int {
        val feeds = listOf(
            R.drawable.feed_pain,
            R.drawable.feed_itachi,
            R.drawable.feed_kisame,
            R.drawable.feed_konan,
            R.drawable.feed_obito
        )
        return feeds.random()
    }
}
