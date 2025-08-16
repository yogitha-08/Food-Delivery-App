package com.foodie.express.models

data class User(
    val mobileNumber: String,
    val selectedLocation: String,
    val address: String = ""
)