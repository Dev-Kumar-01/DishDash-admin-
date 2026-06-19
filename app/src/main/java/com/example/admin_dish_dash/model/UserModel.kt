package com.example.admin_dish_dash.model

data class UserModel(
    val name:String ?= null,
    val nameofRestaurant:String ?= null,
    val email : String ?= null,
    val password:String ?= null
)
