package com.example.attendancemanager

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class SMainActivity : AppCompatActivity() {

    private lateinit var persons: MutableList<Person>
    private lateinit var adapter: PersonAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tvDate = findViewById<TextView>(R.id.tvDate)

        val currentDate = SimpleDateFormat(
            "dd/MM/yyyy",
            Locale.getDefault()
        ).format(Date())

        tvDate.text = "تاريخ اليوم: $currentDate"

        val recyclerView =
            findViewById<RecyclerView>(R.id.recyclerViewPersons)

        persons = mutableListOf(
            Person("أحمد"),
            Person("محمد"),
            Person("علي"),
            Person("محمود"),
            Person("سارة"),
            Person("منة")
        )

        adapter = PersonAdapter(persons)

        recyclerView.layoutManager =
            LinearLayoutManager(this)

        recyclerView.adapter = adapter

        val addPersonLauncher =
            registerForActivityResult(
                ActivityResultContracts.StartActivityForResult()
            ) { result ->

                if (result.resultCode == RESULT_OK) {

                    val name =
                        result.data?.getStringExtra("person_name")

                    if (!name.isNullOrEmpty()) {

                        persons.add(Person(name))

                        adapter.notifyItemInserted(
                            persons.size - 1
                        )
                    }
                }
            }

        val btnAddPerson =
            findViewById<Button>(R.id.btnAddPerson)

        btnAddPerson.setOnClickListener {

            val intent =
                Intent(
                    this,
                    AddPersonActivity::class.java
                )

            addPersonLauncher.launch(intent)
        }
    }
}