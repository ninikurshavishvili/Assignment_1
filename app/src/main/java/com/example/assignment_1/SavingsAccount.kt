package com.example.assignment_1

class SavingsAccount(
    accountNumber: String,
    ownerName: String
) : Account(accountNumber, ownerName) {

    override fun withdraw(amount: Double) {
        if (amount > 500) {
            println("Withdrawal failed. Savings account limit is $500 per transaction.")
        } else {
            super.withdraw(amount)
        }
    }
}
