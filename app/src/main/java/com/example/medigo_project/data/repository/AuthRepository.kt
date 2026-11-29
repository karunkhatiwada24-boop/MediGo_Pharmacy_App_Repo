package com.example.medigo_project.data.repository

import com.example.medigo_project.data.model.User
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class AuthRepository {
    private val _currentUser = MutableStateFlow<User?>(null)
    val currentUser: StateFlow<User?> = _currentUser.asStateFlow()

    private val firebaseAuth: FirebaseAuth? = runCatching { FirebaseAuth.getInstance() }.getOrNull()
    private val firestore: FirebaseFirestore? = runCatching { FirebaseFirestore.getInstance() }.getOrNull()

    init {
        firebaseAuth?.currentUser?.let { fbUser ->
            _currentUser.value = User(
                uid = fbUser.uid,
                email = fbUser.email ?: "",
                fullName = fbUser.displayName ?: "MediGo User"
            )
            // Fetch extra fields from Firestore if available
            firestore?.collection("users")?.document(fbUser.uid)?.get()
                ?.addOnSuccessListener { doc ->
                    if (doc != null && doc.exists()) {
                        val user = doc.toObject(User::class.java)
                        if (user != null) {
                            _currentUser.value = user
                        }
                    }
                }
        }
    }

    fun login(email: String, pass: String, onResult: (Boolean, String?) -> Unit) {
        if (email.isBlank() || pass.isBlank()) {
            onResult(false, "Email and password cannot be empty.")
            return
        }

        if (firebaseAuth != null) {
            firebaseAuth.signInWithEmailAndPassword(email, pass)
                .addOnSuccessListener { authResult ->
                    val uid = authResult.user?.uid ?: ""
                    firestore?.collection("users")?.document(uid)?.get()
                        ?.addOnSuccessListener { doc ->
                            val user = doc.toObject(User::class.java) ?: User(
                                uid = uid,
                                email = email,
                                fullName = authResult.user?.displayName ?: "MediGo User"
                            )
                            _currentUser.value = user
                            onResult(true, null)
                        }
                        ?.addOnFailureListener {
                            _currentUser.value = User(uid = uid, email = email, fullName = "MediGo User")
                            onResult(true, null)
                        }
                }
                .addOnFailureListener { exc ->
                    onResult(false, exc.localizedMessage ?: "Login failed.")
                }
        } else {
            // Mock authentication fallback for offline/preview
            val mockUser = User(
                uid = "mock_user_123",
                fullName = "John Doe",
                email = email,
                phone = "+1 234 567 890",
                address = "123 Health Ave, Medical City"
            )
            _currentUser.value = mockUser
            onResult(true, null)
        }
    }

    fun register(
        fullName: String,
        email: String,
        phone: String,
        address: String,
        pass: String,
        onResult: (Boolean, String?) -> Unit
    ) {
        if (fullName.isBlank() || email.isBlank() || pass.isBlank()) {
            onResult(false, "Please fill in all required fields.")
            return
        }

        if (firebaseAuth != null) {
            firebaseAuth.createUserWithEmailAndPassword(email, pass)
                .addOnSuccessListener { authResult ->
                    val uid = authResult.user?.uid ?: ""
                    val user = User(
                        uid = uid,
                        fullName = fullName,
                        email = email,
                        phone = phone,
                        address = address
                    )
                    firestore?.collection("users")?.document(uid)?.set(user)
                    _currentUser.value = user
                    onResult(true, null)
                }
                .addOnFailureListener { exc ->
                    onResult(false, exc.localizedMessage ?: "Registration failed.")
                }
        } else {
            val user = User(
                uid = "mock_user_${System.currentTimeMillis()}",
                fullName = fullName,
                email = email,
                phone = phone,
                address = address
            )
            _currentUser.value = user
            onResult(true, null)
        }
    }

    fun logout() {
        firebaseAuth?.signOut()
        _currentUser.value = null
    }

    fun resetPassword(email: String, onResult: (Boolean, String?) -> Unit) {
        if (email.isBlank()) {
            onResult(false, "Please enter your email address.")
            return
        }
        if (firebaseAuth != null) {
            firebaseAuth.sendPasswordResetEmail(email)
                .addOnSuccessListener { onResult(true, null) }
                .addOnFailureListener { exc -> onResult(false, exc.localizedMessage) }
        } else {
            onResult(true, null)
        }
    }
}
