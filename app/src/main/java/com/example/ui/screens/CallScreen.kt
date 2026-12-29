package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CallEnd
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Videocam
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
fun CallScreen(isVideo: Boolean, recipientName: String, onEndCall: () -> Unit) {
  Box(
    modifier = Modifier
      .fillMaxSize()
      .background(Color(0xFF0F172A))
  ) {
    if (isVideo) {
      AsyncImage(
        model = "https://images.unsplash.com/photo-1534528741775-53994a69daeb?w=800",
        contentDescription = "Video Call Stream",
        modifier = Modifier.fillMaxSize(),
        contentScale = ContentScale.Crop
      )
      Box(
        modifier = Modifier
          .fillMaxSize()
          .background(Color.Black.copy(alpha = 0.3f))
      )
    }

    Column(
      modifier = Modifier
        .fillMaxSize()
        .padding(32.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.SpaceBetween
    ) {
      Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(top = 48.dp)
      ) {
        if (!isVideo) {
          AsyncImage(
            model = "https://images.unsplash.com/photo-1534528741775-53994a69daeb?w=400",
            contentDescription = null,
            modifier = Modifier
              .size(120.dp)
              .clip(CircleShape),
            contentScale = ContentScale.Crop
          )
          Spacer(modifier = Modifier.height(24.dp))
        }
        Text(text = recipientName, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 24.sp)
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = if (isVideo) "Video Calling..." else "Voice Calling...", color = Color.LightGray, fontSize = 16.sp)
      }

      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(bottom = 32.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
      ) {
        IconButton(
          onClick = {},
          modifier = Modifier
            .size(56.dp)
            .background(Color.White.copy(alpha = 0.2f), CircleShape)
        ) {
          Icon(Icons.Default.Mic, contentDescription = "Mute", tint = Color.White)
        }

        IconButton(
          onClick = onEndCall,
          modifier = Modifier
            .size(72.dp)
            .background(Color.Red, CircleShape)
        ) {
          Icon(Icons.Default.CallEnd, contentDescription = "End Call", tint = Color.White)
        }

        if (isVideo) {
          IconButton(
            onClick = {},
            modifier = Modifier
              .size(56.dp)
              .background(Color.White.copy(alpha = 0.2f), CircleShape)
          ) {
            Icon(Icons.Default.Videocam, contentDescription = "Camera", tint = Color.White)
          }
        }
      }
    }
  }
}
