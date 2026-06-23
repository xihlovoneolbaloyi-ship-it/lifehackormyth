package com.ST10536956.lifehackapp

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ScoreActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_score)

        val scoreText = findViewById<TextView>(R.id.scoreText)
        val feedbackText = findViewById<TextView>(R.id.feedbackText)

        val score = intent.getIntExtra("score", 0)

        scoreText.text = "Score: $score / 5"

        feedbackText.text = when {
            score >= 4 -> "Master Hacker!"
            score >= 2 -> "Good effort!"
            else -> "Stay Safe Online!"
        }
    }
}