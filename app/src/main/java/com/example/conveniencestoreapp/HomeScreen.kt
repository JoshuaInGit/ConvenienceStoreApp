package com.example.conveniencestoreapp

import android.graphics.fonts.FontFamily
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.filled.Search
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: StoreViewModel,
    onNavigateToAdd: () -> Unit,
    onNavigateToCheckout: () -> Unit,
    onNavigateToEdit: (Item) -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    
    // Collect the list from the Database Flow
    val storeItems by viewModel.itemStore.collectAsState(initial = emptyList())

    // Filter items based on search query
    val filteredItems = storeItems.filter {
        it.name.contains(searchQuery, ignoreCase = true) ||
                it.flavor.contains(searchQuery, ignoreCase = true)
    }

    Scaffold(
        containerColor = Color(0XFFF6F6F6),
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = buildAnnotatedString {
                            withStyle(style = SpanStyle(color = Color(0xFF2A2727))) {
                                append("Convenience ")
                            }
                            withStyle(style = SpanStyle(color = Color(0xFFFF0000))) {
                                append("Store")
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            )
        },
        floatingActionButton = {
            Column(horizontalAlignment = androidx.compose.ui.Alignment.End) {
                // Only show checkout button if there are items in the cart
                if (viewModel.itemCart.isNotEmpty()) {
                    ExtendedFloatingActionButton(
                        onClick = onNavigateToCheckout,
                        text = { Text("Checkout (${viewModel.itemCart.size})",
                            color = Color.White) },
                        icon = { Text("🛒") },
                        containerColor = Color(0xFFFF0000)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                }
                
                FloatingActionButton(onClick = onNavigateToAdd,
                    containerColor = Color(0xFFFF0000),
                    modifier = Modifier.size(width = 75.dp, height = 35.dp)) {
                    Text("add", style = MaterialTheme.typography.headlineMedium,
                        fontSize = 16.sp,
                        color = Color.White)

                }
            }
        }
    ) { paddingValues ->
        Column(modifier = Modifier.padding(paddingValues)) {
            // Search Bar
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                label = { Text("Search...",color = Color(0xFFFF0000)) },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search Icon"
                    )
                },
                shape = RoundedCornerShape(32.dp),
                colors = OutlinedTextFieldDefaults.colors(

                    focusedContainerColor = Color(0xFFE8E8E8),
                    unfocusedContainerColor = Color(0xFFE8E8E8),

                    focusedBorderColor = Color.Transparent,
                    unfocusedBorderColor = Color.Transparent
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            )

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(filteredItems) { item ->
                    // Click an item to add it to the cart!
                    ItemCard(
                        item = item,
                        onClick = { viewModel.addItemCart(item) },
                        onEdit = { onNavigateToEdit(item) },
                        onDelete = { viewModel.deleteItem(item) }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ItemCard(
    item: Item,
    onClick: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        onClick = onClick,
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f),verticalArrangement = Arrangement.spacedBy(1.dp))
            {
                Text(text = item.name,
                    color = Color.Black,       // Custom Hex Color (Dark Green)
                    fontSize = 22.sp,                // Size (requires .sp import)
                    fontWeight = FontWeight.Bold,)    // Makes the font thick

                Text(text = buildAnnotatedString {
                    withStyle(
                        style = SpanStyle(
                            color = Color(0xFF484849),
                            fontWeight = FontWeight.Normal,
                            fontSize = 14.sp
                        )
                    ){
                        append("flavor: ")
                    }
                    withStyle(
                            style = SpanStyle(
                                color = Color(0xFF1B1A1A),
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 14.sp
                            )
                            ){
                        append(item.flavor)
                    }
                })
                Text(text = buildAnnotatedString {
                    withStyle(
                        style = SpanStyle(
                            color = Color(0xFF484849),
                            fontWeight = FontWeight.Normal,
                            fontSize = 14.sp
                        )
                    ){
                        append("weight: ")
                    }
                    withStyle(
                        style = SpanStyle(
                            color = Color(0xFF1B1A1A),
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 14.sp
                        )
                    ){
                        append(item.weight)
                    }
                })
                Text(text = buildAnnotatedString {
                    withStyle(
                        style = SpanStyle(
                            color = Color(0xFF484849),
                            fontWeight = FontWeight.Normal,
                            fontSize = 14.sp
                        )
                    ){
                        append("price: ")
                    }
                    withStyle(
                        style = SpanStyle(
                            color = Color(0xFF1B1A1A),
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 14.sp
                        )
                    ){
                        append("${item.price}")
                    }
                })
                Text(
                    text = "Tap to add to cart",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.outline
                )
            }
            Row {
                IconButton(onClick = onEdit) {
                    Icon(Icons.Default.Edit, contentDescription = "Edit", tint = MaterialTheme.colorScheme.primary)
                }
                IconButton(onClick = onDelete) {
                    Icon(Icons.Default.Delete, contentDescription = "Delete", tint = MaterialTheme.colorScheme.error)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomePreview() {
    val fakeViewModel = StoreViewModel(PreviewItemDao())
    HomeScreen(
        viewModel = fakeViewModel,
        onNavigateToAdd = {},
        onNavigateToCheckout = {},
        onNavigateToEdit = {}
    )
}
