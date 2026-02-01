package com.cahyagumelar.geomathquiz.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class User(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val username: String,
    val name: String,
    val age: Int,
    val password: String,
    val createdAt: Long = System.currentTimeMillis()
)