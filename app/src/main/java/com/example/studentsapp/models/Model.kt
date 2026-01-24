package com.example.studentsapp.models

object Model {
    val data = mutableListOf<Student>()

    init {
        for (i in 0..50) {
            data.add(Student("Student $i", "$i", "phone $i", "address $i"))
        }
    }
}