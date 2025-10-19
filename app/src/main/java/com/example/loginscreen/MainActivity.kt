package com.example.loginscreen

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {

    private val validCredentials = mapOf(
        "Pedro" to "Pedro123",
        "Juan" to "Juan123",
        "Admin" to "Admin123"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val usernameEditText = findViewById<TextInputEditText>(R.id.user_name)
        val passwordEditText = findViewById<TextInputEditText>(R.id.password)
        val loginButton = findViewById<Button>(R.id.login_button)

        loginButton.setOnClickListener {
            val username = usernameEditText.text.toString()
            val password = passwordEditText.text.toString()

            if (isValidCredentials(username, password)) {
                Toast.makeText(this, "Login Successful!", Toast.LENGTH_SHORT).show()
                // Create an Intent to navigate to the WelcomeActivity
                val intent = Intent(this, WelcomeActivity::class.java).apply {
                    // Add the username as an "extra" to the Intent
                    putExtra("EXTRA_USERNAME", username)
                }
                startActivity(intent)

            } else {
                Toast.makeText(this, "Invalid username or password", Toast.LENGTH_SHORT).show()
                usernameEditText.setText("")
                passwordEditText.setText("")
            }
        }
    }

    private fun isValidCredentials(username: String, password: String): Boolean {
        return validCredentials.containsKey(username) && validCredentials[username] == password
    }
}
