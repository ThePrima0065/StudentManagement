package com.example.studentmanagement

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "StudentDB"
        private const val DATABASE_VERSION = 1
        private const val TABLE_STUDENTS = "students"

        // Column names
        private const val KEY_ID = "id"
        private const val KEY_NAME = "name"
        private const val KEY_EMAIL = "email"
        private const val KEY_PHONE = "phone"
        private const val KEY_COURSE = "course"
        private const val KEY_YEAR = "year"
        private const val KEY_GPA = "gpa"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val createTable = ("CREATE TABLE " + TABLE_STUDENTS + "("
                + KEY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + KEY_NAME + " TEXT,"
                + KEY_EMAIL + " TEXT,"
                + KEY_PHONE + " TEXT,"
                + KEY_COURSE + " TEXT,"
                + KEY_YEAR + " INTEGER,"
                + KEY_GPA + " REAL"
                + ")")
        db.execSQL(createTable)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_STUDENTS")
        onCreate(db)
    }

    // Add student
    fun addStudent(student: Student): Long {
        val db = this.writableDatabase
        val values = ContentValues().apply {
            put(KEY_NAME, student.name)
            put(KEY_EMAIL, student.email)
            put(KEY_PHONE, student.phone)
            put(KEY_COURSE, student.course)
            put(KEY_YEAR, student.year)
            put(KEY_GPA, student.gpa)
        }
        val id = db.insert(TABLE_STUDENTS, null, values)
        db.close()
        return id
    }

    // Get all students
    fun getAllStudents(): List<Student> {
        val studentList = mutableListOf<Student>()
        val selectQuery = "SELECT * FROM $TABLE_STUDENTS ORDER BY $KEY_NAME"
        val db = this.readableDatabase
        val cursor = db.rawQuery(selectQuery, null)

        if (cursor.moveToFirst()) {
            do {
                val student = Student(
                    id = cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ID)),
                    name = cursor.getString(cursor.getColumnIndexOrThrow(KEY_NAME)),
                    email = cursor.getString(cursor.getColumnIndexOrThrow(KEY_EMAIL)),
                    phone = cursor.getString(cursor.getColumnIndexOrThrow(KEY_PHONE)),
                    course = cursor.getString(cursor.getColumnIndexOrThrow(KEY_COURSE)),
                    year = cursor.getInt(cursor.getColumnIndexOrThrow(KEY_YEAR)),
                    gpa = cursor.getDouble(cursor.getColumnIndexOrThrow(KEY_GPA))
                )
                studentList.add(student)
            } while (cursor.moveToNext())
        }
        cursor.close()
        db.close()
        return studentList
    }

    // Update student
    fun updateStudent(student: Student): Int {
        val db = this.writableDatabase
        val values = ContentValues().apply {
            put(KEY_NAME, student.name)
            put(KEY_EMAIL, student.email)
            put(KEY_PHONE, student.phone)
            put(KEY_COURSE, student.course)
            put(KEY_YEAR, student.year)
            put(KEY_GPA, student.gpa)
        }
        val rowsAffected = db.update(
            TABLE_STUDENTS,
            values,
            "$KEY_ID = ?",
            arrayOf(student.id.toString())
        )
        db.close()
        return rowsAffected
    }

    // Delete student
    fun deleteStudent(id: Int): Int {
        val db = this.writableDatabase
        val rowsDeleted = db.delete(
            TABLE_STUDENTS,
            "$KEY_ID = ?",
            arrayOf(id.toString())
        )
        db.close()
        return rowsDeleted
    }

    // Get student by ID
    fun getStudentById(id: Int): Student? {
        val db = this.readableDatabase
        val cursor = db.query(
            TABLE_STUDENTS,
            null,
            "$KEY_ID = ?",
            arrayOf(id.toString()),
            null, null, null
        )

        return if (cursor.moveToFirst()) {
            Student(
                id = cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ID)),
                name = cursor.getString(cursor.getColumnIndexOrThrow(KEY_NAME)),
                email = cursor.getString(cursor.getColumnIndexOrThrow(KEY_EMAIL)),
                phone = cursor.getString(cursor.getColumnIndexOrThrow(KEY_PHONE)),
                course = cursor.getString(cursor.getColumnIndexOrThrow(KEY_COURSE)),
                year = cursor.getInt(cursor.getColumnIndexOrThrow(KEY_YEAR)),
                gpa = cursor.getDouble(cursor.getColumnIndexOrThrow(KEY_GPA))
            )
        } else {
            null
        }.also {
            cursor.close()
            db.close()
        }
    }
}