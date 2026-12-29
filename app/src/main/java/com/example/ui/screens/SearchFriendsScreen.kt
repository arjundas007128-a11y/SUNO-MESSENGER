package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material.icons.filled.Search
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
import com.example.data.SunoRepository
import com.example.model.UserProfile
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchFriendsScreen(onBack: () -> Unit) {
  var query by remember { mutableStateOf("") }
  var results by remember { mutableStateOf<List<UserProfile>>(emptyList()) }
  val scope = rememberCoroutineScope()
  var requestSentMap by remember { mutableStateOf(mapOf<String, Boolean>()) }

  Scaffold(
    topBar = {
      TopAppBar(
        title = { Text("Search Friends by SUNO ID", fontWeight = FontWeight.Bold) },
        navigationIcon = {
          IconButton(onClick = onBack) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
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
        .padding(16.dp)
    ) {
      OutlinedTextField(
        value = query,
        onValueChange = {
          query = it
          scope.launch {
            results = SunoRepository.searchUsers(it)
          }
        },
        placeholder = { Text("Enter SUNO ID (e.g. @suno_alex)...") },
        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        singleLine = true
      )

      Spacer(modifier = Modifier.height(16.dp))

      LazyColumn(
        verticalArrangement = Arrangement.spacedBy(12.dp)
      ) {
        items(results) { user ->
          val isSent = requestSentMap[user.uid] == true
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
                model = user.avatarUrl,
                contentDescription = null,
                modifier = Modifier
                  .size(50.dp)
                  .clip(CircleShape),
                contentScale = ContentScale.Crop
              )
              Spacer(modifier = Modifier.width(12.dp))
              Column(modifier = Modifier.weight(1f)) {
                Text(text = user.username, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text(text = user.sunoId, fontSize = 14.sp, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Medium)
                Text(text = user.bio, fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1)
              }
              Button(
                onClick = {
                  scope.launch {
                    SunoRepository.sendFriendRequest(user.uid)
                    requestSentMap = requestSentMap + (user.uid to true)
                  }
                },
                enabled = !isSent,
                shape = RoundedCornerShape(10.dp)
              ) {
                Icon(Icons.Default.PersonAdd, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text(if (isSent) "Requested" else "Add")
              }
            }
          }
        }
      }
    }
  }
}
