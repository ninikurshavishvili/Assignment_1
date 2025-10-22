package com.example.assignment_1

class VIPAccount(
    accountNumber: String,
    ownerName: String,
    val transactionFee: Double = 2.0
) : Account(accountNumber, ownerName) {

    override fun withdraw(amount: Double) {
        val totalAmount = amount + transactionFee
        if (getBalance() >= totalAmount) {
            // We can’t directly access `balance`, so we use super.withdraw for the amount only
            // then withdraw the fee as another small deduction
            super.withdraw(amount)
            super.withdraw(transactionFee)
            println("Transaction fee of $$transactionFee applied.")
        } else {
            println("Withdrawal failed. Insufficient funds including the fee.")
        }
    }
}
