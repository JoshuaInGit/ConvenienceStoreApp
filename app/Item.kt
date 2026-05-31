import kotlin.jvm.java

data class Item(
    val id: String = java.util.UUID.randomUUID().toString(),
    val name: String,
    val flavor: String,
    val weight: String,
    val price: Double
)