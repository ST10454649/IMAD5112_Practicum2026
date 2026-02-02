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

class DetailedViewScreen : AppCompatActivity() {

    val NRating = arrayListOf(
        3,
        1,
        2,
        2
    )

    var booksButton: Button? = null
    var averageButton: Button? = null
    var backButton: Button? = null
    var BooksView: TextView? = null
    var averageView: TextView? = null

    var BookText: EditText? = null


    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detailed_view_screen)

        booksButton = findViewById<View>(R.id.booksButton) as Button
        averageButton = findViewById<View>(R.id.averageButton) as Button
        backButton = findViewById<View>(R.id.backButton) as Button
        BooksView = findViewById<View>(R.id.BooksView) as TextView
        averageView = findViewById<View>(R.id.averageView) as TextView
        BookText = findViewById<View>(R.id.BookText) as EditText


        booksButton!!.setOnClickListener {
            val Books = BooksView!!.text.toString()
            val title: String

            when (Books) {
                "You Get Better with Love" -> {
                    title = "Author - Duduzile Ngwenya"
                    "Rating - 3"; "Comment - Poetry"
                }

                "Onion Tears" -> {
                    title = "Shubnum Khan"; "1"; "Fiction"
                }

                "The Hitchhiker's Guide to AI" -> {
                    title = "Authur Goldstuck"; "2"; "Academic"
                }

                "The Whistleblowers" -> {
                    title = "Mandy Weiner"; "2"; "Exposes the danger of being a whistleblower"
                }

                else -> {

                    title = "Invalid Input"

                }
            }

            BooksView!!.text = title

            averageButton!!.setOnClickListener {
                val n1 = 3
                val n2 = 1
                val n3 = 2
                val n4 = 2
                val n5 = 4
                val sad = NRating.sum()
                val extra = NRating.average()


                if ( sad == n1+n2+n3+n4 ) {
                    sad/n5
                }else{

                     NRating.sum()
                }
            }
             NRating.sum()
        }



          backButton!!.setOnClickListener {
            val intent =
                Intent(this, MainActivity::class.java)
            startActivity(intent)}





                ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
                    val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                    v.setPadding(
                        systemBars.left,
                        systemBars.top,
                        systemBars.right,
                        systemBars.bottom
                    )
                    insets
                }
            }
        }
