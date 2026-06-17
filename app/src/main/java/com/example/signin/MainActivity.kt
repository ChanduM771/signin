package com.example.signin

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val uname = findViewById<EditText>(R.id.editText1)
        val passw = findViewById<EditText>(R.id.editText2)
        val btn = findViewById<Button>(R.id.button)

        btn.setOnClickListener {

            val intent =
                Intent(this, DisplayValidation::class.java)

            val pwd = passw.text.toString()

            if (isValidPass(pwd)) {
                intent.putExtra("valid", "Password is Valid")
            } else {
                intent.putExtra("valid", "Password is Not Valid")
            }

            startActivity(intent)
        }
    }

    fun isValidPass(pass: String): Boolean {

        val pattern =
            Regex("^(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$")

        return pattern.matches(pass)
    }
}
