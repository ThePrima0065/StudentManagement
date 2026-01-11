package com.example.studentmanagement

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: StudentAdapter
    private lateinit var dbHelper: DatabaseHelper
    private lateinit var btnAddStudent: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize views
        recyclerView = findViewById(R.id.recyclerView)
        btnAddStudent = findViewById(R.id.btnAddStudent)

        // Initialize database helper
        dbHelper = DatabaseHelper(this)

        // Setup RecyclerView
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Load students from database
        val students = dbHelper.getAllStudents()

        // Setup adapter
        adapter = StudentAdapter(
            students = students,
            onItemClick = { student ->
                // View/Edit student - navigate to UpdateStudentActivity
                val intent = Intent(this, UpdateStudentActivity::class.java)
                intent.putExtra("STUDENT_ID", student.id)
                startActivity(intent)
            },
            onItemLongClick = { student ->
                // Delete student - show confirmation dialog
                showDeleteDialog(student)
            }
        )

        recyclerView.adapter = adapter

        // Add Student button click listener
        btnAddStudent.setOnClickListener {
            startActivity(Intent(this, AddStudentActivity::class.java))
        }

        // Show message if no students
        if (students.isEmpty()) {
            Toast.makeText(this, "No students found. Click 'Add New Student' to add.", Toast.LENGTH_LONG).show()
        }
    }

    override fun onResume() {
        super.onResume()
        // Refresh the list when returning from Add/Edit activities
        refreshStudentList()
    }

    private fun refreshStudentList() {
        val students = dbHelper.getAllStudents()
        adapter.updateList(students)

        // Show/hide empty state message
        if (students.isEmpty()) {
            Toast.makeText(this, "No students found. Add your first student!", Toast.LENGTH_SHORT).show()
        }
    }

    private fun showDeleteDialog(student: Student) {
        androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle("Delete Student")
            .setMessage("Are you sure you want to delete ${student.name}?")
            .setPositiveButton("Delete") { _, _ ->
                val rowsDeleted = dbHelper.deleteStudent(student.id)
                if (rowsDeleted > 0) {
                    Toast.makeText(this, "Student deleted successfully", Toast.LENGTH_SHORT).show()
                    refreshStudentList()
                } else {
                    Toast.makeText(this, "Failed to delete student", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
}