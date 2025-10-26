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
import kotlin.random.Random
import java.lang.Character.toString;

class ErrorActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.error_activity)

        val intent = getIntent();

        val errorTextView = findViewById<TextView>(R.id.error)

        val name = intent.getStringExtra("name")

        val guess = intent.getStringExtra("guess")
        val rightChoice = intent.getStringExtra("rightChoice")

        errorTextView.text = name + ", has escollit el nombre " + guess + " i el nombre que jo he pensat era: " + rightChoice + ", ets una decepció."

        findViewById<Button>(R.id.returnButton).setOnClickListener {
            val newIntent = Intent(this, StartActivity::class.java)

            newIntent.putExtra("name", name)

            startActivity(newIntent)
        }
    }
}