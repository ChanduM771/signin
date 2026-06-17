package com.example.signin

import android.os.Bundle
import android.widget.TextView
import androidx.activity.ComponentActivity

class DisplayValidation : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_validation)

        val display = findViewById<TextView>(R.id.textView)

        val value = intent.getStringExtra("valid")

        display.text = value
    }
}
