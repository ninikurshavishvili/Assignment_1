package com.example.assignment_1

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val savings = SavingsAccount("S101", "George G.")
        val vip = VIPAccount("V202", "Mariam A.")

        savings.deposit(1000.0)
        vip.deposit(1000.0)

        savings.withdraw(600.0)
        savings.withdraw(400.0)
        vip.withdraw(100.0)

        savings.printInfo()
        vip.printInfo()
    }
}
