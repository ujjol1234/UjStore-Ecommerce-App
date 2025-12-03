package com.Uj.UjStore.main.screen.cart

import com.Uj.UjStore.model.OrderShoes

data class CartState(
    val orderReward: List<OrderShoes>,
    val totalRequiredPoint: Int
)
