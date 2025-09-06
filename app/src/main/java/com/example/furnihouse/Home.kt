package com.example.furnihouse

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.button.MaterialButton
import android.widget.ImageView

class Home : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        val button27 = findViewById<MaterialButton>(R.id.button27)
        button27.setOnClickListener {
            val intent = Intent(this, Details::class.java)
            startActivity(intent)
            finish()
        }


        findViewById<ImageView>(R.id.imageView8).apply {
            isClickable = true
            setOnClickListener {
                SearchSheet().show(supportFragmentManager, "search_sheet")
            }
        }

        val cartIcon = findViewById<ImageView>(R.id.imageView9)
        cartIcon.setOnClickListener {
            val intent = Intent(this, Cart::class.java)
            startActivity(intent)
        }

        val button8 = findViewById<MaterialButton>(R.id.button8)
        button8.setOnClickListener {
            val intent = Intent(this, Home::class.java)
            startActivity(intent)
            finish()
        }

        val button9 = findViewById<MaterialButton>(R.id.button9)
        button9.setOnClickListener {
            val intent = Intent(this, AI::class.java)
            startActivity(intent)
            finish()
        }

        val button10 = findViewById<MaterialButton>(R.id.button10)
        button10.setOnClickListener {
            val intent = Intent(this, Save::class.java)
            startActivity(intent)
            finish()
        }

        val button11 = findViewById<MaterialButton>(R.id.button11)
        button11.setOnClickListener {
            val intent = Intent(this, Profile::class.java)
            startActivity(intent)
            finish()
        }

        val button6 = findViewById<MaterialButton>(R.id.button6)
        button6.setOnClickListener {
            val intent = Intent(this, Trend::class.java)
            startActivity(intent)
            finish()
        }

    }

    fun buttonClick(view: View) {}
}
