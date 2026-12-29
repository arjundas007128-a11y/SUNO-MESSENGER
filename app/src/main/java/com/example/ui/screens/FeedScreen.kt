package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.model.Post
import com.example.model.Story

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FeedScreen(onOpenStory: (Story) -> Unit, onOpenCreatePost: () -> Unit) {
  val stories = remember {
    listOf(
      Story("s1", "u1", "Alex", "https://images.unsplash.com/photo-1539571696357-5a69c17a67c6?w=400", "https://images.unsplash.com/photo-1518709268805-4e9042af9f23?w=600"),
      Story("s2", "u2", "Sarah", "https://images.unsplash.com/photo-1494790108377-be9c29b29330?w=400", "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?w=600"),
      Story("s3", "u3", "Mike", "https://images.unsplash.com/photo-1500648767791-00dcc994a43e?w=400", "https://images.unsplash.com/photo-1470071459604-3b5ec3a7fe05?w=600")
    )
  }

  var posts by remember {
    mutableStateOf(
      listOf(
        Post(
          postId = "p1",
          userId = "u1",
          username = "Alex Turner",
          userAvatar = "https://images.unsplash.com/photo-1539571696357-5a69c17a67c6?w=400",
          imageUrl = "https://images.unsplash.com/photo-1511765224389-37f0e77cf0eb?w=800",
          caption = "Building amazing apps with Suno Messenger! 🚀",
          likesCount = 42,
          commentsCount = 8
        ),
        Post(
          postId = "p2",
          userId = "u2",
          username = "Sarah Jenkins",
          userAvatar = "https://images.unsplash.com/photo-1494790108377-be9c29b29330?w=400",
          imageUrl = "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?w=800",
          caption = "Beautiful weekend getaway by the ocean. 🌊",
          likesCount = 128,
          commentsCount = 14
        )
      )
    )
  }

  Scaffold(
    topBar = {
      TopAppBar(
        title = { Text("SUNO FEED", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary) },
        actions = {
          IconButton(onClick = onOpenCreatePost) {
            Icon(Icons.Default.Add, contentDescription = "Create Post")
          }
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
      )
    }
  ) { padding ->
    LazyColumn(
      modifier = Modifier
        .fillMaxSize()
        .padding(padding)
        .background(MaterialTheme.colorScheme.background),
      contentPadding = PaddingValues(vertical = 8.dp)
    ) {
      // 24-hour Stories Row
      item {
        LazyRow(
          contentPadding = PaddingValues(horizontal = 16.dp),
          horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
          items(stories) { story ->
            Column(
              horizontalAlignment = Alignment.CenterHorizontally,
              modifier = Modifier.clickable { onOpenStory(story) }
            ) {
              Box(
                modifier = Modifier
                  .size(72.dp)
                  .background(MaterialTheme.colorScheme.primary, CircleShape)
                  .padding(3.dp)
                  .background(MaterialTheme.colorScheme.surface, CircleShape)
                  .padding(3.dp)
              ) {
                AsyncImage(
                  model = story.userAvatar,
                  contentDescription = null,
                  modifier = Modifier
                    .fillMaxSize()
                    .clip(CircleShape),
                  contentScale = ContentScale.Crop
                )
              }
              Spacer(modifier = Modifier.height(4.dp))
              Text(text = story.username, fontSize = 12.sp, fontWeight = FontWeight.Medium)
            }
          }
        }
        Spacer(modifier = Modifier.height(8.dp))
        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant, thickness = 0.5.dp)
      }

      // Posts List
      items(posts) { post ->
        Card(
          modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp, horizontal = 16.dp),
          shape = RoundedCornerShape(16.dp),
          colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
          Column {
            // Post Header
            Row(
              modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
              verticalAlignment = Alignment.CenterVertically
            ) {
              AsyncImage(
                model = post.userAvatar,
                contentDescription = null,
                modifier = Modifier
                  .size(40.dp)
                  .clip(CircleShape),
                contentScale = ContentScale.Crop
              )
              Spacer(modifier = Modifier.width(12.dp))
              Column {
                Text(text = post.username, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Text(text = "@suno_${post.userId}", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
              }
            }

            // Post Image
            AsyncImage(
              model = post.imageUrl,
              contentDescription = null,
              modifier = Modifier
                .fillMaxWidth()
                .height(300.dp),
              contentScale = ContentScale.Crop
            )

            // Post Actions & Caption
            Column(modifier = Modifier.padding(12.dp)) {
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
              ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                  var liked by remember { mutableStateOf(false) }
                  var likesCount by remember { mutableStateOf(post.likesCount) }
                  IconButton(onClick = {
                    liked = !liked
                    likesCount = if (liked) likesCount + 1 else likesCount - 1
                  }) {
                    Icon(
                      imageVector = if (liked) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                      contentDescription = "Like",
                      tint = if (liked) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface
                    )
                  }
                  Text(text = "$likesCount", fontWeight = FontWeight.Bold)
                }

                IconButton(onClick = { /* Share */ }) {
                  Icon(Icons.Default.Share, contentDescription = "Share")
                }
              }

              Spacer(modifier = Modifier.height(4.dp))
              Text(
                text = buildString {
                  append(post.username)
                  append(" ")
                  append(post.caption)
                },
                fontSize = 14.sp
              )
            }
          }
        }
      }
    }
  }
}
