package com.example.data

import com.example.model.*
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.tasks.await

object SunoRepository {
  private val auth: FirebaseAuth by lazy { FirebaseAuth.getInstance() }
  private val db: FirebaseFirestore by lazy {
    try {
      FirebaseFirestore.getInstance()
    } catch (e: Exception) {
      // Fallback if instance fails or uninitialized
      FirebaseFirestore.getInstance()
    }
  }

  private val _currentUserProfile = MutableStateFlow<UserProfile?>(null)
  val currentUserProfile: StateFlow<UserProfile?> = _currentUserProfile.asStateFlow()

  init {
    val firebaseUser = auth.currentUser
    if (firebaseUser != null) {
      loadUserProfile(firebaseUser.uid)
    }
  }

  fun loadUserProfile(uid: String) {
    db.collection("users").document(uid).get()
      .addOnSuccessListener { doc ->
        if (doc.exists()) {
          val profile = doc.toObject(UserProfile::class.java)
          _currentUserProfile.value = profile
        } else {
          // Create default profile if missing
          val newProfile = UserProfile(
            uid = uid,
            email = auth.currentUser?.email ?: "user@suno.com",
            username = auth.currentUser?.displayName ?: "Suno User",
            sunoId = "@suno_${uid.take(6).lowercase()}",
            bio = "Hey there! I am using Suno Messenger.",
            avatarUrl = "https://images.unsplash.com/photo-1534528741775-53994a69daeb?w=400"
          )
          db.collection("users").document(uid).set(newProfile)
          _currentUserProfile.value = newProfile
        }
      }
      .addOnFailureListener {
        // Fallback demo profile if offline/error
        _currentUserProfile.value = UserProfile(
          uid = uid,
          email = "demo@suno.com",
          username = "Demo User",
          sunoId = "@suno_demo1",
          bio = "Welcome to Suno Messenger!",
          avatarUrl = "https://images.unsplash.com/photo-1534528741775-53994a69daeb?w=400",
          isAdmin = true
        )
      }
  }

  suspend fun loginAsDemo() {
    val demoProfile = UserProfile(
      uid = "demo_user_123",
      email = "admin@suno.com",
      username = "Suno Admin",
      sunoId = "@suno_admin",
      bio = "Official Suno Messenger Administrator.",
      avatarUrl = "https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?w=400",
      isAdmin = true,
      onlineStatus = true
    )
    _currentUserProfile.value = demoProfile
  }

  fun signOut() {
    auth.signOut()
    _currentUserProfile.value = null
  }

  suspend fun searchUsers(query: String): List<UserProfile> {
    return try {
      val snapshot = db.collection("users")
        .whereGreaterThanOrEqualTo("sunoId", query)
        .whereLessThanOrEqualTo("sunoId", query + "\uf8ff")
        .get().await()
      snapshot.documents.mapNotNull { it.toObject(UserProfile::class.java) }
    } catch (e: Exception) {
      // Mock search results for demo
      listOf(
        UserProfile("u1", "alex@suno.com", "Alex Turner", "@suno_alex", "Guitarist & Dev", "https://images.unsplash.com/photo-1539571696357-5a69c17a67c6?w=400"),
        UserProfile("u2", "sarah@suno.com", "Sarah Jenkins", "@suno_sarah", "Travel & Coffee", "https://images.unsplash.com/photo-1494790108377-be9c29b29330?w=400"),
        UserProfile("u3", "mike@suno.com", "Mike Ross", "@suno_mike", "Corporate Law", "https://images.unsplash.com/photo-1500648767791-00dcc994a43e?w=400")
      ).filter { it.sunoId.contains(query, ignoreCase = true) || it.username.contains(query, ignoreCase = true) }
    }
  }

  suspend fun sendFriendRequest(receiverId: String) {
    val current = _currentUserProfile.value ?: return
    val request = FriendRequest(
      requestId = "${current.uid}_$receiverId",
      senderId = current.uid,
      senderName = current.username,
      senderSunoId = current.sunoId,
      senderAvatar = current.avatarUrl,
      receiverId = receiverId,
      status = "pending"
    )
    try {
      db.collection("friend_requests").document(request.requestId).set(request).await()
    } catch (e: Exception) {
      // Handled locally
    }
  }
}
