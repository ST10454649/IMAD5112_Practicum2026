package com.example.mybookstoreapp

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    //declarations of variables

   val Title= arrayOf(
        "You Get Better with Love",
        "Onion Tears",
        "The Hitchhiker's Guide to AI",
        "The Whistleblowers"
   )

    val AuthorN= arrayOf(
        "Duduzile Ngwenya",
        "Shubnum Khan",
        "Authur Goldstuck",
        "Mandy Weiner"
    )

    val NRating= arrayOf(
        3,
        1,
        2,
        2
    )

    val NComment=arrayOf(
        "Poetry",
        "Fiction",
        "Academic",
        "Exposes the danger of being a whistleblower"
    )

    var nextButton: Button? = null
    var titleText: EditText? = null
    var authorText: EditText? = null
    var ratingText: EditText? = null
    var commentText: EditText? = null
    var displaybutton: Button? = null
    var exitButton: Button? = null

    var CheckView: TextView? = null


    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        nextButton = findViewById<View>(R.id.nextButton) as Button
        displaybutton = findViewById<View>(R.id.displayButton) as Button
        exitButton = findViewById<View>(R.id.exitButton) as Button
        titleText = findViewById<View>(R.id.titleText) as EditText
        authorText = findViewById<View>(R.id.authorText) as EditText
        ratingText = findViewById<View>(R.id.ratingText) as EditText
        commentText = findViewById<View>(R.id.commentText) as EditText
        CheckView = findViewById<View>(R.id.CheckView) as TextView

        nextButton!!.setOnClickListener {
            val Book = Title
            val Name = AuthorN
            val Rate = NRating
            val Comment = NComment


            if (titleText == Book && authorText == Name && ratingText == Rate && commentText == Comment ) {
                val intent =
                    Intent(this, DetailedViewScreen::class.java)
                startActivity(intent)

            }else{

                println("Invalid Input")

                val intent =
                    Intent(this, MainActivity::class.java)
                startActivity(intent)
            }

            exitButton!!.setOnClickListener {
                val intent =
                    Intent(this, finish()::class.java)
                startActivity(intent)
            }
        }




        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}