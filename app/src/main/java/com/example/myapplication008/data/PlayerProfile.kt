package com.example.myapplication008.data

data class PlayerProfile(
    val name: String = "",
    val isVip: Boolean = false,
    val soundEnabled: Boolean = true,
    val storageType: String = "Zatím neuloženo",
    val lastSaved: String = "Nikdy"
)