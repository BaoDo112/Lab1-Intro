package com.example.lab1_23520094

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }

    // Hàm này được gọi khi bấm nút "Go to Homework 2"
    fun openSentimentApp(view: View) {
        // Sử dụng Intent để chuyển sang Activity thứ 2
        val intent = Intent(this, SentimentActivity::class.java)
        startActivity(intent)
    }
}