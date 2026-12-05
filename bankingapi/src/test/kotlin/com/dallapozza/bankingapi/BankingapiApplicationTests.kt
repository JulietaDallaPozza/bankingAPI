package com.dallapozza.bankingapi

import com.dallapozza.bankingapi.domain.Account
import java.math.BigDecimal
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.assertThrows

class AccountTest {

	@Test
	fun depositIncreasesBalance() {
		val account = Account("1", "Anna", "anna@example.com", "DE")

		account.deposit(BigDecimal("100"))

		assertEquals(BigDecimal("100"), account.balance)
	}

	@Test
	fun withdrawDecreasesBalance() {
		val account = Account("1", "Anna", "anna@example.com", "DE")

		val depositAmount = BigDecimal("100")
		val withdrawalAmount = BigDecimal("50")

		account.deposit(depositAmount)
		account.withdraw(withdrawalAmount)

		assertEquals(BigDecimal("50"), account.balance)

	}

	@Test
	fun withdrawExactBalanceLeavesZero(){
		val account = Account("1", "Anna", "anna@example.com", "DE")

		account.deposit(BigDecimal("100"))

		val withdrawalAmount = BigDecimal("100")
		account.withdraw(withdrawalAmount)

		assertEquals(BigDecimal("0"), account.balance)


	}

	@Test
	fun cannotWithdrawMoreThanBalance() {
		val account = Account("1", "Anna", "anna@example.com", "DE")
		account.deposit(BigDecimal("100"))

		assertThrows<IllegalArgumentException> {
			account.withdraw(BigDecimal("150"))
		}
	}
}
