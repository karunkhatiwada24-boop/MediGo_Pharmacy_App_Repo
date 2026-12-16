package com.example.medigo_project.ui.screens.cart

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Payment
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.medigo_project.data.model.Order
import com.example.medigo_project.ui.theme.PrimaryTeal
import com.example.medigo_project.viewmodel.AuthViewModel
import com.example.medigo_project.viewmodel.CartViewModel
import com.example.medigo_project.viewmodel.OrderViewModel
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheckoutScreen(
    cartViewModel: CartViewModel,
    authViewModel: AuthViewModel,
    orderViewModel: OrderViewModel,
    onNavigateBack: () -> Unit,
    onOrderPlacedSuccess: (Order) -> Unit
) {
    val cartItems by cartViewModel.cartItems.collectAsState()
    val currentUser by authViewModel.currentUser.collectAsState()
    val isPlacingOrder by orderViewModel.isPlacingOrder.collectAsState()
    val orderError by orderViewModel.orderError.collectAsState()

    var deliveryAddress by remember { mutableStateOf(currentUser?.address ?: "") }
    var selectedPaymentMethod by remember { mutableStateOf("Cash on Delivery") }

    val subtotal = cartItems.sumOf { it.totalPrice }
    val deliveryFee = 50.0
    val totalAmount = subtotal + deliveryFee

    val paymentOptions = listOf("Cash on Delivery", "Credit / Debit Card", "Mobile Wallet (eSewa/Khalti)")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "Checkout Order", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },
        bottomBar = {
            Surface(
                shadowElevation = 8.dp,
                color = MaterialTheme.colorScheme.surface
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(text = "Total Payable", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        Text(
                            text = "Rs. ${String.format(Locale.US, "%.2f", totalAmount)}",
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                            color = PrimaryTeal
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = {
                            orderViewModel.placeOrder(
                                userId = currentUser?.uid ?: "guest_user",
                                items = cartItems,
                                totalAmount = totalAmount,
                                deliveryAddress = deliveryAddress,
                                paymentMethod = selectedPaymentMethod
                            ) { placedOrder ->
                                cartViewModel.clearCart()
                                onOrderPlacedSuccess(placedOrder)
                            }
                        },
                        enabled = !isPlacingOrder && cartItems.isNotEmpty(),
                        colors = ButtonDefaults.buttonColors(containerColor = PrimaryTeal),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                    ) {
                        if (isPlacingOrder) {
                            CircularProgressIndicator(color = Color.White, modifier = Modifier.size(24.dp))
                        } else {
                            Text(text = "Confirm & Place Order", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            // Delivery Address Section
            Text(
                text = "Delivery Address",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = deliveryAddress,
                onValueChange = { deliveryAddress = it },
                label = { Text("Address details") },
                leadingIcon = { Icon(Icons.Default.Home, contentDescription = null) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Payment Method Section
            Text(
                text = "Payment Option",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            paymentOptions.forEach { method ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clickable { selectedPaymentMethod = method },
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (selectedPaymentMethod == method) PrimaryTeal.copy(alpha = 0.1f) else MaterialTheme.colorScheme.surface
                    ),
                    border = CardDefaults.outlinedCardBorder(enabled = selectedPaymentMethod == method)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = selectedPaymentMethod == method,
                            onClick = { selectedPaymentMethod = method },
                            colors = RadioButtonDefaults.colors(selectedColor = PrimaryTeal)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(Icons.Default.Payment, contentDescription = null, tint = PrimaryTeal)
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(text = method, fontWeight = FontWeight.SemiBold)
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Items Summary
            Text(
                text = "Order Items (${cartItems.size})",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            cartItems.forEach { item ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "${item.quantity}x ${item.medicine.name}",
                        modifier = Modifier.weight(1f),
                        maxLines = 1
                    )
                    Text(
                        text = "Rs. ${String.format(Locale.US, "%.2f", item.totalPrice)}",
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            if (orderError != null) {
                Spacer(modifier = Modifier.height(16.dp))
                Text(text = orderError ?: "", color = MaterialTheme.colorScheme.error)
            }

            Spacer(modifier = Modifier.height(30.dp))
        }
    }
}
