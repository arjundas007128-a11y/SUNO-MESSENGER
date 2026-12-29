package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.SmartToy
import androidx.compose.material.icons.filled.VideoCall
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
import com.example.model.UserProfile

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatsScreen(
  onNavigateToChat: (String, String) -> Unit,
  onNavigateToSearch: () -> Unit,
  onOpenAiAssistant: () -> Unit,
  onStartCall: (Boolean, String) -> Unit
) {
  var searchQuery by remember { mutableStateOf("") }

  val chats = remember {
    listOf(
      UserProfile("u1", "alex@suno.com", "Alex Turner", "@suno_alex", "Hey! Check out my new reel.", "https://images.unsplash.com/photo-1539571696357-5a69c17a67c6?w=400", onlineStatus = true),
      UserProfile("u2", "sarah@suno.com", "Sarah Jenkins", "@suno_sarah", "Let's catch up later today!", "https://images.unsplash.com/photo-1494790108377-be9c29b29330?w=400", onlineStatus = false),
      UserProfile("u3", "mike@suno.com", "Mike Ross", "@suno_mike", "Project files sent.", "https://images.unsplash.com/photo-1500648767791-00dcc994a43e?w=400", onlineStatus = true)
    )
  }

  Scaffold(
    topBar = {
      TopAppBar(
        title = { Text("SUNO MESSENGER", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary) },
        actions = {
          IconButton(onClick = onNavigateToSearch) {
            Icon(Icons.Default.Search, contentDescription = "Search Friends")
          }
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
      )
    }
  ) { padding ->
    Column(
      modifier = Modifier
        .fillMaxSize()
        .padding(padding)
        .background(MaterialTheme.colorScheme.background)
    ) {
      // Search Bar
      OutlinedTextField(
        value = searchQuery,
        onValueChange = { searchQuery = it },
        placeholder = { Text("Search chats or SUNO ID...") },
        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 16.dp, vertical = 8.dp),
        shape = RoundedCornerShape(16.dp),
        singleLine = true
      )

      LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
      ) {
        // AI Assistant Card pinned at top
        item {
          Card(
            modifier = Modifier
              .fillMaxWidth()
              .padding(vertical = 6.dp)
              .clickable { onOpenAiAssistant() },
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
          ) {
            Row(
              modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
              verticalAlignment = Alignment.CenterVertically
            ) {
              Box(
                modifier = Modifier
                  .size(56.dp)
                  .background(MaterialTheme.colorScheme.primary, CircleShape),
                contentAlignment = Alignment.Center
              ) {
                Icon(Icons.Default.SmartToy, contentDescription = null, tint = MaterialTheme.colorScheme.onPrimary, modifier = Modifier.size(28.dp))
              }
              Spacer(modifier = Modifier.width(16.dp))
              Column(modifier = Modifier.weight(1f)) {
                Text(text = "Suno AI Assistant", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = MaterialTheme.colorScheme.onPrimaryContainer)
                Spacer(modifier = Modifier.height(2.dp))
                Text(text = "Chat with Gemini AI via Firebase", fontSize = 13.sp, color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f))
              }
            }
          }
          Spacer(modifier = Modifier.height(4.dp))
        }

        items(chats.filter { it.username.contains(searchQuery, true) || it.sunoId.contains(searchQuery, true) }) { user ->
          Card(
            modifier = Modifier
              .fillMaxWidth()
              .padding(vertical = 6.dp)
              .clickable { onNavigateToChat(user.uid, user.username) },
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
          ) {
            Row(
              modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
              verticalAlignment = Alignment.CenterVertically
            ) {
              Box {
                AsyncImage(
                  model = user.avatarUrl,
                  contentDescription = null,
                  modifier = Modifier
                    .size(56.dp)
                    .clip(CircleShape),
                  contentScale = ContentScale.Crop
                )
                if (user.onlineStatus) {
                  Box(
                    modifier = Modifier
                      .size(14.dp)
                      .background(MaterialTheme.colorScheme.primary, CircleShape)
                      .align(Alignment.BottomEnd)
                  )
                }
              }

              Spacer(modifier = Modifier.width(16.dp))

              Column(modifier = Modifier.weight(1f)) {
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.SpaceBetween
                ) {
                  Text(text = user.username, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                  Text(text = "10:42 AM", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = user.bio, fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1)
                Spacer(modifier = Modifier.height(2.dp))
                Text(text = user.sunoId, fontSize = 12.sp, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Medium)
              }

              Spacer(modifier = Modifier.width(8.dp))

              Row {
                IconButton(onClick = { onStartCall(false, user.username) }) {
                  Icon(Icons.Default.Call, contentDescription = "Voice Call", tint = MaterialTheme.colorScheme.primary)
                }
                IconButton(onClick = { onStartCall(true, user.username) }) {
                  Icon(Icons.Default.VideoCall, contentDescription = "Video Call", tint = MaterialTheme.colorScheme.primary)
                }
              }
            }
          }
        }
      }
    }
  }
}
