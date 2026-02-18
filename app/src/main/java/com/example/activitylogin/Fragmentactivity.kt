package com.example.activitylogin

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.activitylogin.databinding.ActivityFragmentactivityBinding
import com.example.activitylogin.databinding.ActivityMain2Binding

class Fragmentactivity : AppCompatActivity() {
    lateinit var binding: ActivityFragmentactivityBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityFragmentactivityBinding.inflate(layoutInflater)
        setContentView(R.layout.activity_fragmentactivity)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun changecolor() {
        println("colorchange")
        binding.main.setBackgroundColor(resources.getColor(R.color.white))
    }
}