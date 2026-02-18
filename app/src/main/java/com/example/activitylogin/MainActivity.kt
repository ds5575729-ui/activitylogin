package com.example.activitylogin

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val googleBtn = findViewById<Button>(R.id.googleBtn)
        val facebookBtn = findViewById<Button>(R.id.facebookBtn)
        val twitterBtn = findViewById<Button>(R.id.twitterBtn)

        // Google
        googleBtn.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW,
                Uri.parse("https://www.google.com"))
            startActivity(intent)
        }

        // Facebook
        facebookBtn.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW,
                Uri.parse("https://www.facebook.com"))
            startActivity(intent)
        }

        // Twitter
        twitterBtn.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW,
                Uri.parse("https://www.twitter.com"))
            startActivity(intent)
        }
    }
}
