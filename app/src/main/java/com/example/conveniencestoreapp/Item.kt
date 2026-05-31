package com.example.conveniencestoreapp

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(tableName = "items")
data class Item(
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val flavor: String,
    val weight: String,
    val price: Double,
)
