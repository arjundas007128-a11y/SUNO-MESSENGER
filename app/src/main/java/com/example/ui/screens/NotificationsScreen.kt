package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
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
import com.example.model.FriendRequest

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotificationsScreen() {
  var requests by remember {
    mutableStateOf(
      listOf(
        FriendRequest("r1", "u4", "David Miller", "@suno_david", "https://images.unsplash.com/photo-1522075469751-3a6694fb2f61?w=400", "me", "pending"),
        FriendRequest("r2", "u5", "Emma Watson", "@suno_emma", "https://images.unsplash.com/photo-1534528741775-53994a69daeb?w=400", "me", "pending")
      )
    )
  }

  Scaffold(
    topBar = {
      TopAppBar(
        title = { Text("NOTIFICATIONS", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary) },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
      )
    }
  ) { padding ->
    LazyColumn(
      modifier = Modifier
        .fillMaxSize()
        .padding(padding)
        .background(MaterialTheme.colorScheme.background),
      contentPadding = PaddingValues(16.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
      item {
        Text("Friend Requests", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
      }

      items(requests) { req ->
        Card(
          shape = RoundedCornerShape(16.dp),
          colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
          Row(
            modifier = Modifier
              .fillMaxWidth()
              .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            AsyncImage(
              model = req.senderAvatar,
              contentDescription = null,
              modifier = Modifier
                .size(48.dp)
                .clip(CircleShape),
              contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
              Text(text = req.senderName, fontWeight = FontWeight.Bold, fontSize = 15.sp)
              Text(text = req.senderSunoId, fontSize = 13.sp, color = MaterialTheme.colorScheme.primary)
            }
            if (req.status == "pending") {
              Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                  onClick = {
                    requests = requests.map { if (it.requestId == req.requestId) it.copy(status = "accepted") else it }
                  },
                  shape = RoundedCornerShape(8.dp),
                  contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                ) {
                  Text("Accept", fontSize = 12.sp)
                }
                OutlinedButton(
                  onClick = {
                    requests = requests.filter { it.requestId != req.requestId }
                  },
                  shape = RoundedCornerShape(8.dp),
                  contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                ) {
                  Text("Reject", fontSize = 12.sp)
                }
              }
            } else {
              Text(text = "Accepted", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            }
          }
        }
      }
    }
  }
}
