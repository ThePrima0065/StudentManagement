package com.example.studentmanagement

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class UpdateStudentActivity : AppCompatActivity() {

    private lateinit var etName: EditText
    private lateinit var etEmail: EditText
    private lateinit var etPhone: EditText
    private lateinit var etCourse: EditText
    private lateinit var etYear: EditText
    private lateinit var etGPA: EditText
    private lateinit var btnUpdate: Button
    private lateinit var btnDelete: Button
    private lateinit var dbHelper: DatabaseHelper

    private var studentId = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_update_student)

        dbHelper = DatabaseHelper(this)
        studentId = intent.getIntExtra("STUDENT_ID", -1)

        etName = findViewById(R.id.etName)
        etEmail = findViewById(R.id.etEmail)
        etPhone = findViewById(R.id.etPhone)
        etCourse = findViewById(R.id.etCourse)
        etYear = findViewById(R.id.etYear)
        etGPA = findViewById(R.id.etGPA)
        btnUpdate = findViewById(R.id.btnUpdate)
        btnDelete = findViewById(R.id.btnDelete)

        if (studentId == -1) {
            finish()
            return
        }

        loadStudentData()

        btnUpdate.setOnClickListener {
            updateStudent()
        }

        btnDelete.setOnClickListener {
            deleteStudent()
        }
    }

    private fun loadStudentData() {
        val student = dbHelper.getStudentById(studentId)
        student?.let {
            etName.setText(it.name)
            etEmail.setText(it.email)
            etPhone.setText(it.phone)
            etCourse.setText(it.course)
            etYear.setText(it.year.toString())
            etGPA.setText(it.gpa.toString())
        }
    }

    private fun updateStudent() {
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
            id = studentId,
            name = name,
            email = email,
            phone = phone,
            course = course,
            year = year,
            gpa = gpa
        )

        val rowsAffected = dbHelper.updateStudent(student)
        if (rowsAffected > 0) {
            Toast.makeText(this, "Student updated successfully", Toast.LENGTH_SHORT).show()
            finish()
        } else {
            Toast.makeText(this, "Failed to update student", Toast.LENGTH_SHORT).show()
        }
    }

    private fun deleteStudent() {
        val rowsDeleted = dbHelper.deleteStudent(studentId)
        if (rowsDeleted > 0) {
            Toast.makeText(this, "Student deleted successfully", Toast.LENGTH_SHORT).show()
            finish()
        } else {
            Toast.makeText(this, "Failed to delete student", Toast.LENGTH_SHORT).show()
        }
    }
}