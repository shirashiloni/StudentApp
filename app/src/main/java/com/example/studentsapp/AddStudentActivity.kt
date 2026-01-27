package com.example.studentsapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.studentsapp.models.Student

class AddStudentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_add_student)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val nameEt: EditText = findViewById(R.id.add_student_name)
        val idEt: EditText = findViewById(R.id.add_student_id)
        val phoneEt: EditText = findViewById(R.id.add_student_phone)
        val addressEt: EditText = findViewById(R.id.add_student_address)
        val checkedCb: CheckBox = findViewById(R.id.add_student_checkbox)
        val addBtn: Button = findViewById(R.id.add_student_add_btn)
        val cancelBtn: Button = findViewById(R.id.add_student_cancel_btn)

        addBtn.setOnClickListener {
            val name = nameEt.text.toString()
            val id = idEt.text.toString()
            val phone = phoneEt.text.toString()
            val address = addressEt.text.toString()
            val checked = checkedCb.isChecked
            val student = Student(name, id, phone, address, checked)
            val resultIntent = Intent()
            resultIntent.putExtra("student", student)
            setResult(RESULT_OK, resultIntent)
            finish()
        }

        cancelBtn.setOnClickListener {
            setResult(RESULT_CANCELED)
            finish()
        }
    }
}