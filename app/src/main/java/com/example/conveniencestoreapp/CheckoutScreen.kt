package com.example.conveniencestoreapp

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheckoutScreen(viewModel: StoreViewModel, onBack: () -> Unit) {
    var customerAmount by remember { mutableStateOf("") }
    val totalPrice = viewModel.getTotalPrice()
    val amountPaid = customerAmount.toDoubleOrNull() ?: 0.0
    val change = if (amountPaid >= totalPrice) amountPaid - totalPrice else 0.0

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Checkout") },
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
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            Text(text = "Selected Items", style = MaterialTheme.typography.headlineSmall)
            LazyColumn(modifier = Modifier.weight(1f)) {
                items(viewModel.itemCart) { item ->
                    ListItem(
                        headlineContent = { Text(item.name) },
                        supportingContent = { Text(item.flavor) },
                        trailingContent = { Text("$${item.price}") }
                    )
                }
            }

            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

            Text(
                text = "Total: $${"%.2f".format(totalPrice)}",
                style = MaterialTheme.typography.headlineMedium,
                color = Color.Black
            )

            OutlinedTextField(
                value = customerAmount,
                onValueChange = { customerAmount = it },
                label = { Text("Customer Paid Amount") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Change: $${"%.2f".format(change)}",
                style = MaterialTheme.typography.headlineSmall,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    viewModel.clearCart()
                    onBack()
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFFF0000) // Your bright red color
                ),
                modifier = Modifier.fillMaxWidth(),
                enabled = amountPaid >= totalPrice && viewModel.itemCart.isNotEmpty()
            ) {
                Text("Complete Transaction")
            }
        }
    }
}
