package com.example.ufstocks

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class CLOTHINGLIST : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_clothinglist)

        // Find the "G. 11-12 Clothing" button by its ID
        val buttonClothingG1112 = findViewById<Button>(R.id.button15)

        // Set click listener to handle action when button is pressed
        buttonClothingG1112.setOnClickListener {
            onG1112ClothingClick(it)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    /**
     * XML OnClick Handler for the "G. 11-12 Clothing" button (button15)
     */
    fun onG1112ClothingClick(view: View) {
        val intent = Intent(this, CruzReserve::class.java)
        startActivity(intent)
    }
}
