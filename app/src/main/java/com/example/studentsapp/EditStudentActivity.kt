package com.example.studentsapp

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.example.studentsapp.models.Student

const val RESULT_DELETE = 2

class EditStudentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_student)

        val student = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra("student", Student::class.java)
        } else {
            intent.getParcelableExtra<Student>("student")
        }

        if (student != null) {
            val nameEt: EditText = findViewById(R.id.edit_student_name)
            val idEt: EditText = findViewById(R.id.edit_student_id)
            val phoneEt: EditText = findViewById(R.id.edit_student_phone)
            val addressEt: EditText = findViewById(R.id.edit_student_address)
            val checkedCb: CheckBox = findViewById(R.id.edit_student_checkbox)
            val saveBtn: Button = findViewById(R.id.edit_student_save_btn)
            val cancelBtn: Button = findViewById(R.id.edit_student_cancel_btn)
            val deleteBtn: Button = findViewById(R.id.edit_student_delete_btn)

            nameEt.setText(student.name)
            idEt.setText(student.id)
            phoneEt.setText(student.phone)
            addressEt.setText(student.address)
            checkedCb.isChecked = student.isChecked

            saveBtn.setOnClickListener {
                val updatedStudent = student.copy(
                    name = nameEt.text.toString(),
                    id = idEt.text.toString(),
                    phone = phoneEt.text.toString(),
                    address = addressEt.text.toString(),
                    isChecked = checkedCb.isChecked
                )
                val resultIntent = Intent()
                resultIntent.putExtra("original_student", student)
                resultIntent.putExtra("updated_student", updatedStudent)
                setResult(RESULT_OK, resultIntent)
                finish()
            }

            cancelBtn.setOnClickListener {
                setResult(RESULT_CANCELED)
                finish()
            }

            deleteBtn.setOnClickListener {
                val resultIntent = Intent()
                resultIntent.putExtra("student", student)
                setResult(RESULT_DELETE, resultIntent)
                finish()
            }
        }
    }
}