package com.example.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.RssFeed
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

sealed class Screen(val route: String, val title: String, val icon: androidx.compose.ui.graphics.vector.ImageVector) {
  object Chats : Screen("chats", "Chats", Icons.Default.Chat)
  object Feed : Screen("feed", "Feed", Icons.Default.RssFeed)
  object Reels : Screen("reels", "Reels", Icons.Default.PlayArrow)
  object Notifications : Screen("notifications", "Alerts", Icons.Default.Notifications)
  object Profile : Screen("profile", "Profile", Icons.Default.Person)
}

@Composable
fun MainScaffold(onLogout: () -> Unit) {
  var selectedTab by remember { mutableStateOf<Screen>(Screen.Chats) }
  var currentSubScreen by remember { mutableStateOf<String?>(null) }
  var activeChatRecipient by remember { mutableStateOf<Pair<String, String>?>(null) }
  var activeCall by remember { mutableStateOf<Triple<Boolean, String, Boolean>?>(null) } // isVideo, recipientName, active

  val call = activeCall
  if (call != null && call.third) {
    CallScreen(
      isVideo = call.first,
      recipientName = call.second,
      onEndCall = { activeCall = null }
    )
    return
  }

  val recipient = activeChatRecipient
  if (recipient != null) {
    ChatDetailScreen(
      recipientId = recipient.first,
      recipientName = recipient.second,
      onBack = { activeChatRecipient = null },
      onStartCall = { isVideo, name -> activeCall = Triple(isVideo, name, true) }
    )
    return
  }

  if (currentSubScreen == "search") {
    SearchFriendsScreen(onBack = { currentSubScreen = null })
    return
  }

  if (currentSubScreen == "admin") {
    AdminDashboardScreen(onBack = { currentSubScreen = null })
    return
  }

  if (currentSubScreen == "ai_assistant") {
    AiAssistantScreen(onBack = { currentSubScreen = null })
    return
  }

  Scaffold(
    bottomBar = {
      NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        tonalElevation = 8.dp
      ) {
        val items = listOf(Screen.Chats, Screen.Feed, Screen.Reels, Screen.Notifications, Screen.Profile)
        items.forEach { screen ->
          NavigationBarItem(
            icon = { Icon(screen.icon, contentDescription = screen.title) },
            label = { Text(screen.title) },
            selected = selectedTab == screen,
            onClick = { selectedTab = screen }
          )
        }
      }
    }
  ) { padding ->
    Box(modifier = Modifier
      .fillMaxSize()
      .padding(padding)) {
      when (selectedTab) {
        Screen.Chats -> ChatsScreen(
          onNavigateToChat = { uid, name -> activeChatRecipient = Pair(uid, name) },
          onNavigateToSearch = { currentSubScreen = "search" },
          onOpenAiAssistant = { currentSubScreen = "ai_assistant" },
          onStartCall = { isVideo, name -> activeCall = Triple(isVideo, name, true) }
        )
        Screen.Feed -> FeedScreen(
          onOpenStory = {},
          onOpenCreatePost = {}
        )
        Screen.Reels -> ReelsScreen()
        Screen.Notifications -> NotificationsScreen()
        Screen.Profile -> ProfileScreen(
          onOpenAdmin = { currentSubScreen = "admin" },
          onLogout = onLogout
        )
      }
    }
  }
}
