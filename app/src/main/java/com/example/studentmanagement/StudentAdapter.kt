package com.example.studentmanagement

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class StudentAdapter(
    private var students: List<Student>,
    private val onItemClick: (Student) -> Unit,
    private val onItemLongClick: (Student) -> Unit
) : RecyclerView.Adapter<StudentAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvName: TextView = view.findViewById(R.id.tvName)
        val tvCourse: TextView = view.findViewById(R.id.tvCourse)
        val tvYear: TextView = view.findViewById(R.id.tvYear)
        val tvGPA: TextView = view.findViewById(R.id.tvGPA)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_student, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val student = students[position]

        holder.tvName.text = student.name
        holder.tvCourse.text = student.course
        holder.tvYear.text = "Year ${student.year}"
        holder.tvGPA.text = "GPA: ${student.gpa}"

        holder.itemView.setOnClickListener {
            onItemClick(student)
        }

        holder.itemView.setOnLongClickListener {
            onItemLongClick(student)
            true
        }
    }

    override fun getItemCount() = students.size

    fun updateList(newList: List<Student>) {
        students = newList
        notifyDataSetChanged()
    }
}