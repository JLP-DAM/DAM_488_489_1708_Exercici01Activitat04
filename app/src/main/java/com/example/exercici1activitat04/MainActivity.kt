package com.example.exercici1activitat04

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView
import java.text.DateFormat
import java.util.Calendar

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val calendar = Calendar.getInstance().time;
        val dateFormat = DateFormat.getDateInstance(DateFormat.FULL).format(calendar)

        val dateTextView = findViewById<TextView>(R.id.date)
        dateTextView.text = dateFormat

        val nameEditText = findViewById<EditText>(R.id.name)

        val startButton = findViewById<Button>(R.id.startButton)

        startButton.setOnClickListener {
            val name = nameEditText.text.toString()

            val intent = Intent(this, StartActivity::class.java)
            intent.putExtra("name", name)
            startActivity(intent)
        }
    }
}