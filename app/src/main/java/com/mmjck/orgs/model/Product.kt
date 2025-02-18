package com.mmjck.orgs.model

import java.math.BigDecimal

class Product(
    val name: String,
    val description: String,
    val value: BigDecimal,
    val url: String? = null,
)