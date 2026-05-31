package com.example.conveniencestoreapp

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class StoreViewModel(private val itemDao: ItemDao) : ViewModel() {
    // 1. Inventory is now a Flow from the Database
    val itemStore: Flow<List<Item>> = itemDao.getAllItems()

    // 2. The Cart remains in memory (resets on app close)
    val itemCart = mutableStateListOf<Item>()

    // 3. Add to Database using Coroutines
    fun addItem(name: String, flavor: String, weight: String, price: Double) {
        viewModelScope.launch {
            val newItem = Item(name = name, flavor = flavor, weight = weight, price = price)
            itemDao.insertItem(newItem)
        }
    }

    // 4. Update an existing item
    fun updateItem(id: String, name: String, flavor: String, weight: String, price: Double) {
        viewModelScope.launch {
            val updatedItem = Item(id = id, name = name, flavor = flavor, weight = weight, price = price)
            itemDao.insertItem(updatedItem)
        }
    }

    // 5. Delete an item
    fun deleteItem(item: Item) {
        viewModelScope.launch {
            itemDao.deleteItem(item)
            // Also remove from cart if it's there
            itemCart.removeAll { it.id == item.id }
        }
    }

    // 6. Cart logic
    fun addItemCart(item: Item) {
        itemCart.add(item)
    }

    fun clearCart() {
        itemCart.clear()
    }

    fun getTotalPrice(): Double {
        return itemCart.sumOf { it.price }
    }
}
