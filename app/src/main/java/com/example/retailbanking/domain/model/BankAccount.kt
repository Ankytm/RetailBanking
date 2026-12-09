package com.example.retailbanking.domain.model

data class BankAccount(
    val type: String,
    val maskedNumber: String,
    val balance: String
)

object MockAccounts {
    val all = listOf(
        BankAccount("Current Account", "**** 1234", "£5,250.00"),
        BankAccount("Savings Account", "**** 5678", "£12,750.00"),
        BankAccount("Credit Card", "**** 9012", "£1,200.00")
    )
}