package com.example.assignment_1

open class Account(
    val accountNumber: String,
    val ownerName: String
) {
    private var balance: Double = 0.0

    fun getBalance(): Double {
        return balance
    }

    fun deposit(amount: Double) {
        if (amount > 0) {
            balance += amount
            println("Deposit of $$amount successful. New balance: $$balance")
        } else {
            println("Deposit amount must be greater than 0.")
        }
    }

    open fun withdraw(amount: Double) {
        if (amount > 0 && balance >= amount) {
            balance -= amount
            println("Withdrawal of $$amount successful. New balance: $$balance")
        } else {
            println("Withdrawal failed. Insufficient funds or invalid amount.")
        }
    }

    fun printInfo() {
        println("Account Number: $accountNumber")
        println("Owner Name: $ownerName")
        println("Current Balance: $$balance")
        println("-------------------------")
    }
}
