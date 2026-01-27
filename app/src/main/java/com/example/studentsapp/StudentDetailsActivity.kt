package com.example.studentsapp

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.CheckBox
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.example.studentsapp.models.Student
import com.example.studentsapp.RESULT_DELETE

class StudentDetailsActivity : AppCompatActivity() {

    private var student: Student? = null

    private val editStudentLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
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
                student = updatedStudent
                displayStudent()
                val resultIntent = Intent()
                resultIntent.putExtra("original_student", originalStudent)
                resultIntent.putExtra("updated_student", updatedStudent)
                setResult(RESULT_OK, resultIntent)
            }
        } else if (it.resultCode == RESULT_DELETE) {
            val resultIntent = Intent()
            resultIntent.putExtra("student", it.data?.getParcelableExtra<Student>("student"))
            setResult(RESULT_DELETE, resultIntent)
            finish()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_student_details)

        student = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra("student", Student::class.java)
        } else {
            intent.getParcelableExtra<Student>("student")
        }

        val toolbar: Toolbar = findViewById(R.id.student_details_toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        displayStudent()
    }

    private fun displayStudent() {
        student?.let { 
            val nameTv: TextView = findViewById(R.id.student_details_name)
            val idTv: TextView = findViewById(R.id.student_details_id)
            val phoneTv: TextView = findViewById(R.id.student_details_phone)
            val addressTv: TextView = findViewById(R.id.student_details_address)
            val checkedCb: CheckBox = findViewById(R.id.student_details_checkbox)

            nameTv.text = it.name
            idTv.text = it.id
            phoneTv.text = it.phone
            addressTv.text = it.address
            checkedCb.isChecked = it.isChecked
            checkedCb.isEnabled = false
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.student_details_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.student_details_menu_edit -> {
                val intent = Intent(this, EditStudentActivity::class.java)
                intent.putExtra("student", student)
                editStudentLauncher.launch(intent)
                true
            }
            android.R.id.home -> {
                finish()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}