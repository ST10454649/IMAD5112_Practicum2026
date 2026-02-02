Source Code

Activity_Main.kt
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



DetailedViewScreenkt :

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
