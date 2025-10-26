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

class SuccessActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.success_activity)

        val intent = getIntent();

        val successTextView = findViewById<TextView>(R.id.success)

        val name = intent.getStringExtra("name")

        val guess = intent.getStringExtra("guess")
        val rightChoice = intent.getStringExtra("rightChoice")

        successTextView.text = "Enhorabona " + name + ", has escollit el nombre " + guess + " i el nombre que jo he pensat era: " + rightChoice + "."

        findViewById<Button>(R.id.returnButton).setOnClickListener {
            val newIntent = Intent(this, StartActivity::class.java)

            newIntent.putExtra("name", name)

            startActivity(newIntent)
        }
    }
}