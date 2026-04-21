package com.example.patientsymptomcheckerapp

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etPatientName = findViewById<EditText>(R.id.etPatientName)
        val etPatientAge = findViewById<EditText>(R.id.etPatientAge)
        val cbFever = findViewById<CheckBox>(R.id.cbFever)
        val cbCough = findViewById<CheckBox>(R.id.cbCough)
        val cbHeadache = findViewById<CheckBox>(R.id.cbHeadache)
        val cbStomachPain = findViewById<CheckBox>(R.id.cbStomachPain)
        val radioGroupSeverity = findViewById<RadioGroup>(R.id.radioGroupSeverity)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)
        val tvSummary = findViewById<TextView>(R.id.tvSummary)

        btnSubmit.setOnClickListener {
            val name = etPatientName.text.toString().trim()
            val age = etPatientAge.text.toString().trim()

            if (name.isEmpty() || age.isEmpty()) {
                Toast.makeText(this, "Please enter name and age", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val symptoms = mutableListOf<String>()
            if (cbFever.isChecked) symptoms.add("Fever")
            if (cbCough.isChecked) symptoms.add("Cough")
            if (cbHeadache.isChecked) symptoms.add("Headache")
            if (cbStomachPain.isChecked) symptoms.add("Stomach Pain")

            val severity = when (radioGroupSeverity.checkedRadioButtonId) {
                R.id.rbMild -> "Mild"
                R.id.rbModerate -> "Moderate"
                R.id.rbSevere -> "Severe"
                else -> "Not selected"
            }

            val symptomText = if (symptoms.isEmpty()) "No symptoms selected" else symptoms.joinToString(", ")

            val summary = """
                Patient Name: $name
                Age: $age
                Symptoms: $symptomText
                Severity: $severity
            """.trimIndent()
            
            tvSummary.text = summary
            
            // Clear inputs after submission
            etPatientName.text.clear()
            etPatientAge.text.clear()
            cbFever.isChecked = false
            cbCough.isChecked = false
            cbHeadache.isChecked = false
            cbStomachPain.isChecked = false
            radioGroupSeverity.clearCheck()
            
            Toast.makeText(this, "Assessment Submitted", Toast.LENGTH_SHORT).show()
        }
    }
}
