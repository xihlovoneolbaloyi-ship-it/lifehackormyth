package com.ST10536956.lifehackapp

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class QuizActivity : AppCompatActivity() {

    private lateinit var questionText: TextView
    private lateinit var feedbackText: TextView

    private var currentIndex = 0
    private var score = 0

    private val questions = listOf(
        Question("Putting phone in rice fixes water damage", false, "Rice doesn't fully remove moisture."),
        Question("Keyboard shortcuts improve productivity", true, "They save time."),
        Question("Charging overnight damages battery", false, "Modern phones prevent overcharging."),
        Question("Drinking water improves focus", true, "Hydration helps brain function."),
        Question("Cracking knuckles causes arthritis", false, "No scientific proof.")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        questionText = findViewById(R.id.questionText)
        feedbackText = findViewById(R.id.feedbackText)

        val hackBtn = findViewById<Button>(R.id.hackButton)
        val mythBtn = findViewById<Button>(R.id.mythButton)
        val nextBtn = findViewById<Button>(R.id.nextButton)

        showQuestion()

        hackBtn.setOnClickListener { checkAnswer(true) }
        mythBtn.setOnClickListener { checkAnswer(false) }

        nextBtn.setOnClickListener {
            currentIndex++

            if (currentIndex < questions.size) {
                showQuestion()
                feedbackText.text = ""
            } else {
                Log.d("QUIZ", "Quiz finished")

                val intent = Intent
                intent.putExtra("score", score)
                startActivity(intent)
            }
        }
    }

    private fun showQuestion() {
        questionText.text = questions[currentIndex].text
        Log.d("QUIZ", "Showing question $currentIndex")
    }

    private fun checkAnswer(userAnswer: Boolean) {
        val correct = questions[currentIndex].isHack

        if (userAnswer == correct) {
            feedbackText.text = "Correct!"
            score++
        } else {
            feedbackText.text = "Wrong!"
        }

        Log.d("QUIZ", "Score: $score")
    }
}