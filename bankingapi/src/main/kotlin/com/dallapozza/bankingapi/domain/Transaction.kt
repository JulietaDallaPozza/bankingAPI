package com.dallapozza.bankingapi.domain

import java.math.BigDecimal
import java.time.Instant

class Transaction (
    val id: String,
    val accountId: String,
    val amount: BigDecimal,
    val type: TransactionType,
    ) {
    val date: Instant = Instant.now()
}
