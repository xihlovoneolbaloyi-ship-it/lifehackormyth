package com.ST10536956.lifehackapp

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val startBtn = findViewById<Button>(R.id.startButton)

        startBtn.setOnClickListener {
            Log.d("APP", "Start button clicked")

            val intent = Intent
            startActivity(intent)
        }
    }
}