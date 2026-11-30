package com.dallapozza.bankingapi.domain
import java.math.BigDecimal

class Account(
    val id: String,
    val name: String,
    val email: String,
    val country: String,
    val amount: BigDecimal,

) {
    var balance: BigDecimal = BigDecimal.ZERO
        private set

    fun deposit(amount: BigDecimal) {
        if (amount <= BigDecimal.ZERO) {
            throw IllegalArgumentException("Amount must be greater than zero")
        }
        balance = balance + amount  //balance += amount
    }

    fun withdraw(amount: BigDecimal) {
        if (amount <= BigDecimal.ZERO) {
            throw IllegalArgumentException("Amount must be greater than zero")
        }

        if (amount >= balance) {
            throw IllegalArgumentException("Amount must be greater than balance")
        }
        balance = balance - amount //balance -= amount
    }
}