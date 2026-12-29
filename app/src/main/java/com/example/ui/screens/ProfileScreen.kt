package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Public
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(onOpenAdmin: () -> Unit, onLogout: () -> Unit) {
  val profile by SunoRepository.currentUserProfile.collectAsState()
  var isPrivate by remember { mutableStateOf(profile?.isPrivate ?: false) }

  Scaffold(
    topBar = {
      TopAppBar(
        title = { Text("MY PROFILE", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary) },
        actions = {
          if (profile?.isAdmin == true) {
            IconButton(onClick = onOpenAdmin) {
              Icon(Icons.Default.AdminPanelSettings, contentDescription = "Admin Dashboard", tint = MaterialTheme.colorScheme.primary)
            }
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
        .padding(24.dp),
      horizontalAlignment = Alignment.CenterHorizontally
    ) {
      Box {
        AsyncImage(
          model = profile?.avatarUrl ?: "https://images.unsplash.com/photo-1534528741775-53994a69daeb?w=400",
          contentDescription = null,
          modifier = Modifier
            .size(100.dp)
            .clip(CircleShape),
          contentScale = ContentScale.Crop
        )
      }

      Spacer(modifier = Modifier.height(16.dp))

      Text(text = profile?.username ?: "Suno User", fontWeight = FontWeight.Bold, fontSize = 22.sp)
      Text(text = profile?.sunoId ?: "@suno_user", fontWeight = FontWeight.SemiBold, fontSize = 15.sp, color = MaterialTheme.colorScheme.primary)

      Spacer(modifier = Modifier.height(8.dp))
      Text(text = profile?.bio ?: "Suno Messenger Member", fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)

      Spacer(modifier = Modifier.height(24.dp))

      // Account Privacy Toggle Card
      Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
      ) {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween
        ) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
              imageVector = if (isPrivate) Icons.Default.Lock else Icons.Default.Public,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column {
              Text(text = if (isPrivate) "Private Account" else "Public Account", fontWeight = FontWeight.Bold)
              Text(text = if (isPrivate) "Only approved friends see posts" else "Anyone can view profile and posts", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
          }
          Switch(checked = isPrivate, onCheckedChange = { isPrivate = it })
        }
      }

      Spacer(modifier = Modifier.height(16.dp))

      Button(
        onClick = {},
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp)
      ) {
        Icon(Icons.Default.Edit, contentDescription = null)
        Spacer(modifier = Modifier.width(8.dp))
        Text("Edit Profile")
      }

      Spacer(modifier = Modifier.height(12.dp))

      OutlinedButton(
        onClick = {
          SunoRepository.signOut()
          onLogout()
        },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.error)
      ) {
        Text("Sign Out")
      }
    }
  }
}
