package com.example.lab1_23520094

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class SentimentActivity : AppCompatActivity() {

    // Khai báo biến trễ (lateinit) cho các thành phần UI
    private lateinit var inputText: EditText
    private lateinit var resultEmoji: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sentiment)

        // Ánh xạ ID
        inputText = findViewById(R.id.inputText)
        resultEmoji = findViewById(R.id.resultEmoji)
    }

    // Hàm xử lý khi bấm nút Submit
    fun onAnalyzeClick(view: View) {
        val userInput = inputText.text.toString()

        // Kiểm tra rỗng và dùng Toast (Slide trang 17)
        if (userInput.isEmpty()) {
            Toast.makeText(this, "Please enter some text", Toast.LENGTH_SHORT).show()
            return
        }

        // Fake logic phân tích cảm xúc
        if (userInput.lowercase().contains("tacos") || userInput.lowercase().contains("good")) {
            resultEmoji.text = "😃"
        } else {
            resultEmoji.text = "😢"
        }
    }
}