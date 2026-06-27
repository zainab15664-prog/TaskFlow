package com.example.attendancemanager

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent

class AddPersonActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_person)

        val etName = findViewById<EditText>(R.id.etName)
        val btnSave = findViewById<Button>(R.id.btnSave)

        btnSave.setOnClickListener {

            val name = etName.text.toString()

            if (name.isEmpty()) {
                Toast.makeText(
                    this,
                    "ادخل اسم الشخص",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                Toast.makeText(
                    this,
                    "تم حفظ $name",
                    Toast.LENGTH_SHORT
                ).show()

                val resultlntent = Intent()
                resultlntent.putExtra("person_name",name)

                setResult(RESULT_OK,resultlntent)
                finish()
            }
        }
    }
}