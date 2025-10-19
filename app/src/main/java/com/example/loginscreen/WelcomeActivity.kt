package com.example.loginscreen

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView // Import TextView
import androidx.appcompat.app.AppCompatActivity

class WelcomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.welcome_layout)

        // 1. Get the username from the Intent that started this activity
        val username = intent.getStringExtra("EXTRA_USERNAME")

        // 2. Find the TextView for the welcome message
        val welcomeMessageTextView = findViewById<TextView>(R.id.welcome_message)

        // 3. Set the personalized welcome text
        // The ?.let block ensures this code only runs if the username is not null
        username?.let {
            welcomeMessageTextView.text = "Welcome, $it!"
        }

        val logoutButton = findViewById<Button>(R.id.logout_button)
        logoutButton.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }
    }
}
