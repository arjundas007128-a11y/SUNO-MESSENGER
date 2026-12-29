package com.example.model

data class UserProfile(
  val uid: String = "",
  val email: String = "",
  val username: String = "",
  val sunoId: String = "",
  val bio: String = "",
  val avatarUrl: String = "",
  val isPrivate: Boolean = false,
  val onlineStatus: Boolean = true,
  val lastSeen: Long = System.currentTimeMillis(),
  val isAdmin: Boolean = false
)

data class ChatMessage(
  val messageId: String = "",
  val senderId: String = "",
  val receiverId: String = "",
  val text: String = "",
  val timestamp: Long = System.currentTimeMillis(),
  val mediaUrl: String = "",
  val isRead: Boolean = false
)

data class Post(
  val postId: String = "",
  val userId: String = "",
  val username: String = "",
  val userAvatar: String = "",
  val imageUrl: String = "",
  val caption: String = "",
  val likesCount: Int = 0,
  val commentsCount: Int = 0,
  val timestamp: Long = System.currentTimeMillis()
)

data class Reel(
  val reelId: String = "",
  val userId: String = "",
  val username: String = "",
  val userAvatar: String = "",
  val videoUrl: String = "",
  val caption: String = "",
  val likesCount: Int = 0,
  val commentsCount: Int = 0,
  val timestamp: Long = System.currentTimeMillis()
)

data class Story(
  val storyId: String = "",
  val userId: String = "",
  val username: String = "",
  val userAvatar: String = "",
  val mediaUrl: String = "",
  val timestamp: Long = System.currentTimeMillis()
)

data class FriendRequest(
  val requestId: String = "",
  val senderId: String = "",
  val senderName: String = "",
  val senderSunoId: String = "",
  val senderAvatar: String = "",
  val receiverId: String = "",
  val status: String = "pending" // pending, accepted, rejected
)

data class NotificationItem(
  val notificationId: String = "",
  val userId: String = "",
  val title: String = "",
  val body: String = "",
  val type: String = "general", // message, friend_request, like, comment
  val timestamp: Long = System.currentTimeMillis(),
  val isRead: Boolean = false
)

data class ReportItem(
  val reportId: String = "",
  val reporterId: String = "",
  val reportedUserId: String = "",
  val targetPostId: String = "",
  val reason: String = "",
  val timestamp: Long = System.currentTimeMillis(),
  val status: String = "pending" // pending, resolved
)
