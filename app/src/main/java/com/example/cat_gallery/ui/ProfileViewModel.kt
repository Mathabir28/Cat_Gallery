package com.example.cat_gallery.ui

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class ProfileViewModel(application: Application) : AndroidViewModel(application) {
    private val sharedPrefs = application.getSharedPreferences("profile_prefs", Context.MODE_PRIVATE)

    private val _name = MutableStateFlow(sharedPrefs.getString("name", "Mirzania Ahza") ?: "")
    val name: StateFlow<String> = _name

    private val _email = MutableStateFlow(sharedPrefs.getString("email", "anyasenja28@gmail.com") ?: "")
    val email: StateFlow<String> = _email

    private val _imageUri = MutableStateFlow(sharedPrefs.getString("image_uri", null))
    val imageUri: StateFlow<String?> = _imageUri

    fun updateProfile(newName: String, newEmail: String, newImageUri: String?) {
        _name.value = newName
        _email.value = newEmail
        _imageUri.value = newImageUri

        sharedPrefs.edit().apply {
            putString("name", newName)
            putString("email", newEmail)
            putString("image_uri", newImageUri)
            apply()
        }
    }
}
