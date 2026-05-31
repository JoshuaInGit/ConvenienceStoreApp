import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel

class StoreViewModel : ViewModel() {
    // PHASE 2 GOALS:
    // 1. Create a list for the Items in the store.
    val itemStore = mutableStateListOf<Item>()
    // 2. Create a list for the Items in the customer's cart.
    val itemCart = mutableStateListOf<Item>()
    // 3. Create a function to add a new Item.
    fun addItem(name:String,flavor:String,weight:String,price:Double){
        val newItem = Item(name = name, flavor = flavor, weight = weight, price = price)
        itemStore.add(newItem)
    }
    // 4. Create a function to add an item to the cart.
    fun addItemCart(Item: Item){
        itemCart.add(Item)
    }
    // 5. Create a function to clear the cart.
    fun clearCart() {
        itemCart.clear()
    }
    // 6. Create a function to calculate the total price.
    fun getTotalPrice(): Double {
        return itemCart.sumOf { it.price }
    }
}