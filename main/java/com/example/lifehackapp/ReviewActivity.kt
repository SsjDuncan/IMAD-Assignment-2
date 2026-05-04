package com.example.lifehackapp

import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ReviewActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_review)

        val layout = findViewById<LinearLayout>(R.id.reviewLayout)
//this will show them their choices and what the got wrong and right
        val questions = arrayOf(
            "Anime are just japanese cartoons",
            "Anime is for kids",
            "Anime is better than live action",
            "Anime has no adult themes",
            "Anime is not popular"
        )
//shows which are correct or wrong
        val answers = arrayOf(true, false, true, false, false)

        for (i in questions.indices) {
            val tv = TextView(this)
            val answerText = if (answers[i]) "Fan" else "Fake"
            tv.text = "${questions[i]}\nAnswer: $answerText\n"
            tv.setPadding(0, 0, 0, 20)
            layout.addView(tv)
        }
    }
}
