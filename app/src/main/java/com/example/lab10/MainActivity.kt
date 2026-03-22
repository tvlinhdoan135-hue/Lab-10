package com.example.lab10

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val tvCount = findViewById<TextView>(R.id.tvCount)
        val btnStart = findViewById<Button>(R.id.btnStart)

        btnStart.setOnClickListener {
            // Disable button to prevent multiple threads
            btnStart.isEnabled = false
            tvCount.text = "0"
            
            // Start a background thread
            Thread {
                for (i in 1..10) {
                    try {
                        // Sleep for 1 second
                        Thread.sleep(1000)
                    } catch (e: InterruptedException) {
                        e.printStackTrace()
                    }

                    // Update UI on the main thread
                    runOnUiThread {
                        tvCount.text = i.toString()
                    }
                }

                // Show Toast when counting is finished
                runOnUiThread {
                    Toast.makeText(this@MainActivity, "Đã đếm xong!", Toast.LENGTH_SHORT).show()
                    btnStart.isEnabled = true
                }
            }.start()
        }
    }
}
