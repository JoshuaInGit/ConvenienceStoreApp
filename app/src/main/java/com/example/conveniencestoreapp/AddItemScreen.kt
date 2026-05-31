package com.example.conveniencestoreapp

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddItemScreen(
    viewModel: StoreViewModel,
    onBack: () -> Unit,
    itemToEdit: Item? = null
) {
    // Step 1: Create your "remembered" variables
    var name by remember { mutableStateOf(itemToEdit?.name ?: "") }
    var flavor by remember { mutableStateOf(itemToEdit?.flavor ?: "") }
    var weight by remember { mutableStateOf(itemToEdit?.weight ?: "") }
    var price by remember { mutableStateOf(itemToEdit?.price?.toString() ?: "") }

    val isEditing = itemToEdit != null

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (isEditing) "Edit items" else "Add items") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        // Step 2: Use ONE Column to hold everything
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp) // This adds space between items
        ) {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Item Name") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = flavor,
                onValueChange = { flavor = it },
                label = { Text("Flavor") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = weight,
                onValueChange = { weight = it },
                label = { Text("Weight (e.g. 50g)") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = price,
                onValueChange = { price = it },
                label = { Text("Price") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Step 3: The "Post" Button
            Button(
                onClick = {
                    val priceDouble = price.toDoubleOrNull() ?: 0.0
                    if (isEditing) {
                        viewModel.updateItem(itemToEdit!!.id, name, flavor, weight, priceDouble)
                    } else {
                        viewModel.addItem(name, flavor, weight, priceDouble)
                    }
                    onBack()
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFFF0000) // Your bright red color
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (isEditing) "Update Item" else "Post Item",color = Color.White)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AddItemPreview() {
    AddItemScreen(viewModel = StoreViewModel(PreviewItemDao()), onBack = {})
}
