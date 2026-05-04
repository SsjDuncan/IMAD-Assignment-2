package com.example.lifehackapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class QuizActivity : AppCompatActivity() {

    var index = 0
    var score = 0

    lateinit var questionText: TextView
    lateinit var feedbackText: TextView

    val questions = arrayOf(
        //this array will hold all the questions that the user will be asked
        "Anime are just japanese cartoons",
        "Anime is for kids",
        "Anime is better than live action",
        "Anime has no adult themes",
        "Anime is not popular"
    )

    val answers = arrayOf(true, false, true, false, false)

    val explanations = arrayOf(
        //this array holds all of the responces
        "Fan!: Anime are japanese cartoons.",
        "Fan!: kids will not understand more anime.",
        "Fan!: Due to the freedom of animation.",
        "Fake!: Anime Does have adult themes.",
        "Fake!: Anime IS very popular in this day and age."
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        questionText = findViewById(R.id.questionText)
        feedbackText = findViewById(R.id.feedText)
//this holds all the buttons witheir corresponding IDs
        val hackButton = findViewById<Button>(R.id.hackButton)
        val mythButton = findViewById<Button>(R.id.mythButton)
        val nextButton = findViewById<Button>(R.id.nextButton)

        loadQuestion()
//this will insure all the choices the user makes are verified via seeing true or false
        hackButton.setOnClickListener { checkAnswer(true) }
        mythButton.setOnClickListener { checkAnswer(false) }

        nextButton.setOnClickListener {
            index++
            //this is for the next question to appear
            if (index < questions.size) {
                loadQuestion()
                feedbackText.text = ""
            } else {
                val intent = Intent(this, ScoreActivity::class.java)
                //the score value keeps all the answers from the user while the questions.
                // .size value only keeps the total value
                intent.putExtra("score", score)
                intent.putExtra("total", questions.size)
                startActivity(intent)
                finish()
            }
        }
    }

    fun loadQuestion() {
        questionText.text = questions[index]
    }

    fun checkAnswer(userAnswer: Boolean) {
        if (userAnswer == answers[index]) {
            feedbackText.text = "Correct! 🎉\n${explanations[index]}"
            score++
        } else {
            feedbackText.text = "Wrong! ❌\n${explanations[index]}"
        }
    }
}

