package com.example.conveniencestoreapp

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class PreviewItemDao : ItemDao {
    override fun getAllItems(): Flow<List<Item>> = flowOf(emptyList())
    override suspend fun insertItem(item: Item) {}
    override suspend fun deleteItem(item: Item) {}
}
