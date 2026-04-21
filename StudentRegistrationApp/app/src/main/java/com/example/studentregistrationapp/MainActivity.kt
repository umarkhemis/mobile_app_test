package com.example.studentregistrationapp

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // 1. Enable True Edge-to-Edge (Full Screen)
        enableEdgeToEdge()
        
        setContentView(R.layout.activity_main)

        // 2. Adjust Padding for System Bars (Status & Navigation)
        val mainLayout = findViewById<View>(R.id.main)
        ViewCompat.setOnApplyWindowInsetsListener(mainLayout) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Initialize UI Elements
        val etStudentName = findViewById<TextInputEditText>(R.id.etStudentName)
        val etAge = findViewById<TextInputEditText>(R.id.etAge)
        val etClassLevel = findViewById<TextInputEditText>(R.id.etClassLevel)
        val etParentContact = findViewById<TextInputEditText>(R.id.etParentContact)
        val btnSubmit = findViewById<MaterialButton>(R.id.btnSubmit)
        val navLogo = findViewById<ImageView>(R.id.navLogo)

        // 3. Navbar Logo Interaction
        navLogo.setOnClickListener {
            Toast.makeText(this, "XulReg: Excellence in Education", Toast.LENGTH_SHORT).show()
        }

        // 4. Registration Logic
        btnSubmit.setOnClickListener {
            val name = etStudentName.text.toString().trim()
            val age = etAge.text.toString().trim()
            val classLevel = etClassLevel.text.toString().trim()
            val contact = etParentContact.text.toString().trim()
            
            if (name.isNotEmpty() && age.isNotEmpty()) {
                // Success Message
                val successMessage = "✨ Registration Successful for $name!"
                Toast.makeText(this, successMessage, Toast.LENGTH_LONG).show()
                
                // Clear all input fields
                clearForm(etStudentName, etAge, etClassLevel, etParentContact)
                
                // Hide focus/keyboard
                currentFocus?.clearFocus()
            } else {
                Toast.makeText(this, "⚠️ Please enter Name and Age to continue.", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun clearForm(vararg fields: TextInputEditText) {
        for (field in fields) {
            field.text?.clear()
        }
    }
}
