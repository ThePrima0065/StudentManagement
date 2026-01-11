package com.example.studentmanagement

data class Student(
    val id: Int = 0,
    val name: String,
    val email: String,
    val phone: String,
    val course: String,
    val year: Int,
    val gpa: Double = 0.0
)