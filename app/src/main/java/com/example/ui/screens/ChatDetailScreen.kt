package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.VideoCall
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.ChatMessage

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatDetailScreen(
  recipientId: String,
  recipientName: String,
  onBack: () -> Unit,
  onStartCall: (Boolean, String) -> Unit
) {
  var messageText by remember { mutableStateOf("") }
  var messages by remember {
    mutableStateOf(
      listOf(
        ChatMessage("m1", recipientId, "me", "Hey there! Welcome to Suno Messenger.", System.currentTimeMillis() - 3600000),
        ChatMessage("m2", "me", recipientId, "Hi $recipientName! Great to be connected.", System.currentTimeMillis() - 1800000),
        ChatMessage("m3", recipientId, "me", "Let's test out the voice and video calling features!", System.currentTimeMillis() - 600000)
      )
    )
  }

  Scaffold(
    topBar = {
      TopAppBar(
        title = {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
              modifier = Modifier
                .size(36.dp)
                .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.2f), CircleShape),
              contentAlignment = Alignment.Center
            ) {
              Text(text = recipientName.take(1), color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column {
              Text(text = recipientName, fontWeight = FontWeight.Bold, fontSize = 16.sp)
              Text(text = "Online", fontSize = 12.sp, color = MaterialTheme.colorScheme.primary)
            }
          }
        },
        navigationIcon = {
          IconButton(onClick = onBack) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
          }
        },
        actions = {
          IconButton(onClick = { onStartCall(false, recipientName) }) {
            Icon(Icons.Default.Call, contentDescription = "Voice Call", tint = MaterialTheme.colorScheme.primary)
          }
          IconButton(onClick = { onStartCall(true, recipientName) }) {
            Icon(Icons.Default.VideoCall, contentDescription = "Video Call", tint = MaterialTheme.colorScheme.primary)
          }
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
      )
    },
    bottomBar = {
      Surface(
        tonalElevation = 4.dp,
        color = MaterialTheme.colorScheme.surface
      ) {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          OutlinedTextField(
            value = messageText,
            onValueChange = { messageText = it },
            placeholder = { Text("Type a message...") },
            modifier = Modifier
              .weight(1f)
              .heightIn(min = 50.dp),
            shape = RoundedCornerShape(24.dp),
            maxLines = 4
          )
          Spacer(modifier = Modifier.width(8.dp))
          IconButton(
            onClick = {
              if (messageText.isNotBlank()) {
                messages = messages + ChatMessage(
                  messageId = System.currentTimeMillis().toString(),
                  senderId = "me",
                  receiverId = recipientId,
                  text = messageText,
                  timestamp = System.currentTimeMillis()
                )
                messageText = ""
              }
            },
            modifier = Modifier
              .size(48.dp)
              .background(MaterialTheme.colorScheme.primary, CircleShape)
          ) {
            Icon(Icons.AutoMirrored.Filled.Send, contentDescription = "Send", tint = MaterialTheme.colorScheme.onPrimary)
          }
        }
      }
    }
  ) { padding ->
    Box(
      modifier = Modifier
        .fillMaxSize()
        .padding(padding)
        .background(MaterialTheme.colorScheme.background)
    ) {
      LazyColumn(
        modifier = Modifier
          .fillMaxSize()
          .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(vertical = 16.dp)
      ) {
        items(messages) { msg ->
          val isMe = msg.senderId == "me"
          Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = if (isMe) Alignment.CenterEnd else Alignment.CenterStart
          ) {
            Surface(
              shape = RoundedCornerShape(
                topStart = 16.dp,
                topEnd = 16.dp,
                bottomStart = if (isMe) 16.dp else 4.dp,
                bottomEnd = if (isMe) 4.dp else 16.dp
              ),
              color = if (isMe) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
              tonalElevation = if (isMe) 0.dp else 2.dp,
              modifier = Modifier.widthIn(max = 280.dp)
            ) {
              Column(modifier = Modifier.padding(12.dp)) {
                Text(
                  text = msg.text,
                  color = if (isMe) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface,
                  fontSize = 15.sp
                )
              }
            }
          }
        }
      }
    }
  }
}
