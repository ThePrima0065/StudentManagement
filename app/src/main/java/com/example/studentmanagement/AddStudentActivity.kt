package com.example.studentmanagement

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AddStudentActivity : AppCompatActivity() {

    private lateinit var etName: EditText
    private lateinit var etEmail: EditText
    private lateinit var etPhone: EditText
    private lateinit var etCourse: EditText
    private lateinit var etYear: EditText
    private lateinit var etGPA: EditText
    private lateinit var btnSave: Button
    private lateinit var dbHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_student)

        dbHelper = DatabaseHelper(this)

        etName = findViewById(R.id.etName)
        etEmail = findViewById(R.id.etEmail)
        etPhone = findViewById(R.id.etPhone)
        etCourse = findViewById(R.id.etCourse)
        etYear = findViewById(R.id.etYear)
        etGPA = findViewById(R.id.etGPA)
        btnSave = findViewById(R.id.btnSave)

        btnSave.setOnClickListener {
            saveStudent()
        }
    }

    private fun saveStudent() {
        val name = etName.text.toString().trim()
        val email = etEmail.text.toString().trim()
        val phone = etPhone.text.toString().trim()
        val course = etCourse.text.toString().trim()
        val year = etYear.text.toString().toIntOrNull() ?: 1
        val gpa = etGPA.text.toString().toDoubleOrNull() ?: 0.0

        if (name.isEmpty() || email.isEmpty()) {
            Toast.makeText(this, "Please fill required fields", Toast.LENGTH_SHORT).show()
            return
        }

        val student = Student(
            name = name,
            email = email,
            phone = phone,
            course = course,
            year = year,
            gpa = gpa
        )

        val id = dbHelper.addStudent(student)
        if (id > 0) {
            Toast.makeText(this, "Student added successfully", Toast.LENGTH_SHORT).show()
            finish()
        } else {
            Toast.makeText(this, "Failed to add student", Toast.LENGTH_SHORT).show()
        }
    }
}