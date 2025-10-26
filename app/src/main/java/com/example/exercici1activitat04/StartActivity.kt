package com.example.exercici1activitat04

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView
import java.text.DateFormat
import java.util.Calendar
import kotlin.random.Random
import java.lang.Character.toString;

class StartActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.start_activity)

        val intent = getIntent();

        val welcomeTextView = findViewById<TextView>(R.id.welcome)

        welcomeTextView.text = "Benvingut/da " + (intent.getStringExtra("name") ?: "Sense Nom") + ", adivina un nombre de 1 a 3 (inclosos)"

        val guessEditText = findViewById<EditText>(R.id.guess)
        val tryButton = findViewById<Button>(R.id.tryButton)

        tryButton.setOnClickListener {
            val guess = guessEditText.text.toString()

            val rightChoice = Random.nextInt(1, 3).toString()

            var newIntent: Intent

            newIntent = if (guess == rightChoice) {
                Intent(this, SuccessActivity::class.java)
            } else {
                Intent(this, ErrorActivity::class.java)
            }

            newIntent.putExtra("name", intent.getStringExtra("name"))
            newIntent.putExtra("rightChoice", rightChoice)
            newIntent.putExtra("guess", guess)

            Log.d("TEST", rightChoice + ", " + guess)

            startActivity(newIntent)
        }

        findViewById<Button>(R.id.returnButton).setOnClickListener {
            val newIntent = Intent(this, MainActivity::class.java)

            startActivity(newIntent)
        }
    }
}