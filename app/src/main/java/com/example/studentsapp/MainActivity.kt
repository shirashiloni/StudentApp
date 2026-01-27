package com.example.studentsapp

import StudentRecyclerAdapter
import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.studentsapp.models.Student
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: StudentRecyclerAdapter

    private val addStudentLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
        if (it.resultCode == RESULT_OK) {
            val student = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                it.data?.getParcelableExtra("student", Student::class.java)
            } else {
                it.data?.getParcelableExtra<Student>("student")
            }
            if (student != null) {
                adapter.addStudent(student)
                recyclerView.smoothScrollToPosition(adapter.itemCount - 1)
            }
        }
    }

    private val detailsLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
        if (it.resultCode == RESULT_OK) {
            val originalStudent = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                it.data?.getParcelableExtra("original_student", Student::class.java)
            } else {
                it.data?.getParcelableExtra<Student>("original_student")
            }
            val updatedStudent = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                it.data?.getParcelableExtra("updated_student", Student::class.java)
            } else {
                it.data?.getParcelableExtra<Student>("updated_student")
            }
            if (originalStudent != null && updatedStudent != null) {
                adapter.updateStudent(originalStudent, updatedStudent)
            }
        } else if (it.resultCode == RESULT_DELETE) {
            val student = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                it.data?.getParcelableExtra("student", Student::class.java)
            } else {
                it.data?.getParcelableExtra<Student>("student")
            }
            if (student != null) {
                adapter.deleteStudent(student)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val addStudentButton: FloatingActionButton = findViewById(R.id.student_details_add_student_button)
        addStudentButton.setOnClickListener {
            val intent = Intent(this, AddStudentActivity::class.java)
            addStudentLauncher.launch(intent)
        }

        recyclerView = findViewById(R.id.student_list_rv)
        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = StudentRecyclerAdapter(detailsLauncher = detailsLauncher)
        recyclerView.adapter = adapter
    }
}