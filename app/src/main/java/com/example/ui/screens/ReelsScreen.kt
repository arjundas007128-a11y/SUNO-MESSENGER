package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Comment
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage

@Composable
fun ReelsScreen() {
  var liked by remember { mutableStateOf(false) }
  var likesCount by remember { mutableStateOf(1450) }

  Box(
    modifier = Modifier
      .fillMaxSize()
      .background(Color.Black)
  ) {
    // Reel Video Placeholder background
    AsyncImage(
      model = "https://images.unsplash.com/photo-1518709268805-4e9042af9f23?w=800",
      contentDescription = "Reel Video",
      modifier = Modifier.fillMaxSize(),
      contentScale = ContentScale.Crop
    )

    // Overlay Gradient / Details
    Box(
      modifier = Modifier
        .fillMaxSize()
        .background(Color.Black.copy(alpha = 0.3f))
        .padding(16.dp),
      contentAlignment = Alignment.BottomStart
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Bottom
      ) {
        // User Info & Caption
        Column(
          modifier = Modifier
            .weight(1f)
            .padding(end = 16.dp)
        ) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            AsyncImage(
              model = "https://images.unsplash.com/photo-1539571696357-5a69c17a67c6?w=400",
              contentDescription = null,
              modifier = Modifier
                .size(40.dp)
                .clip(CircleShape),
              contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column {
              Text(text = "Alex Turner", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
              Text(text = "@suno_alex", color = Color.LightGray, fontSize = 12.sp)
            }
          }
          Spacer(modifier = Modifier.height(12.dp))
          Text(
            text = "Enjoying the sunset rhythm on Suno Messenger! 🎵✨ #suno #reel #music",
            color = Color.White,
            fontSize = 14.sp
          )
        }

        // Action Buttons (Like, Comment, Share)
        Column(
          horizontalAlignment = Alignment.CenterHorizontally,
          verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
          Column(horizontalAlignment = Alignment.CenterHorizontally) {
            IconButton(
              onClick = {
                liked = !liked
                likesCount = if (liked) likesCount + 1 else likesCount - 1
              },
              modifier = Modifier
                .size(48.dp)
                .background(Color.Black.copy(alpha = 0.5f), CircleShape)
            ) {
              Icon(
                imageVector = if (liked) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                contentDescription = "Like",
                tint = if (liked) Color.Red else Color.White
              )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = "$likesCount", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
          }

          Column(horizontalAlignment = Alignment.CenterHorizontally) {
            IconButton(
              onClick = {},
              modifier = Modifier
                .size(48.dp)
                .background(Color.Black.copy(alpha = 0.5f), CircleShape)
            ) {
              Icon(Icons.Default.Comment, contentDescription = "Comments", tint = Color.White)
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = "120", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
          }

          IconButton(
            onClick = {},
            modifier = Modifier
              .size(48.dp)
              .background(Color.Black.copy(alpha = 0.5f), CircleShape)
          ) {
            Icon(Icons.Default.Share, contentDescription = "Share", tint = Color.White)
          }
        }
      }
    }
  }
}
