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
import androidx.compose.material.icons.filled.SmartToy
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import com.google.firebase.ai.type.ThinkingLevel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

data class AiMessage(
  val id: String,
  val text: String,
  val isUser: Boolean
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AiAssistantScreen(onBack: () -> Unit) {
  var inputMessage by remember { mutableStateOf("") }
  var messages by remember {
    mutableStateOf(
      listOf(
        AiMessage("1", "Hello! I am your Suno AI Assistant powered by Gemini. Ask me anything, generate social captions, or brainstorm ideas!", false)
      )
    )
  }
  var isLoading by remember { mutableStateOf(false) }
  val scope = rememberCoroutineScope()

  val generativeModel = remember {
    try {
      Firebase.ai.generativeModel(
        modelName = "gemini-3.5-flash-lite",
        generationConfig = generationConfig {
          thinkingConfig = thinkingConfig {
            thinkingLevel = ThinkingLevel.MINIMAL
          }
        }
      )
    } catch (e: Exception) {
      null
    }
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
              Icon(Icons.Default.SmartToy, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(20.dp))
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column {
              Text("Suno AI Assistant", fontWeight = FontWeight.Bold, fontSize = 16.sp)
              Text("Powered by Firebase AI Logic", fontSize = 11.sp, color = MaterialTheme.colorScheme.primary)
            }
          }
        },
        navigationIcon = {
          IconButton(onClick = onBack) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
          }
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
      )
    },
    bottomBar = {
      Surface(tonalElevation = 4.dp, color = MaterialTheme.colorScheme.surface) {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          OutlinedTextField(
            value = inputMessage,
            onValueChange = { inputMessage = it },
            placeholder = { Text("Ask Suno AI...") },
            modifier = Modifier.weight(1f),
            shape = RoundedCornerShape(24.dp),
            maxLines = 3
          )
          Spacer(modifier = Modifier.width(8.dp))
          IconButton(
            onClick = {
              if (inputMessage.isNotBlank() && !isLoading) {
                val userText = inputMessage
                inputMessage = ""
                messages = messages + AiMessage(System.currentTimeMillis().toString(), userText, true)
                isLoading = true

                scope.launch {
                  val aiResponseText = withContext(Dispatchers.IO) {
                    try {
                      if (generativeModel != null) {
                        val response = generativeModel.generateContent(userText)
                        response.text ?: "No response generated."
                      } else {
                        "AI model not initialized."
                      }
                    } catch (e: Exception) {
                      "Error generating response: ${e.localizedMessage}"
                    }
                  }
                  messages = messages + AiMessage((System.currentTimeMillis() + 1).toString(), aiResponseText, false)
                  isLoading = false
                }
              }
            },
            modifier = Modifier
              .size(48.dp)
              .background(MaterialTheme.colorScheme.primary, CircleShape),
            enabled = !isLoading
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
          Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = if (msg.isUser) Alignment.CenterEnd else Alignment.CenterStart
          ) {
            Surface(
              shape = RoundedCornerShape(16.dp),
              color = if (msg.isUser) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
              tonalElevation = if (msg.isUser) 0.dp else 2.dp,
              modifier = Modifier.widthIn(max = 300.dp)
            ) {
              Column(modifier = Modifier.padding(12.dp)) {
                Text(
                  text = msg.text,
                  color = if (msg.isUser) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface,
                  fontSize = 15.sp
                )
              }
            }
          }
        }

        if (isLoading) {
          item {
            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.CenterStart) {
              Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surface,
                tonalElevation = 2.dp
              ) {
                Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                  CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
                  Spacer(modifier = Modifier.width(8.dp))
                  Text("Suno AI is thinking...", fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
              }
            }
          }
        }
      }
    }
  }
}
