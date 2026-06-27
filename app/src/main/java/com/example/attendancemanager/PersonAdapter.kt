package com.example.attendancemanager

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

class PersonAdapter(
    private val persons: MutableList<Person>
) : RecyclerView.Adapter<PersonAdapter.PersonViewHolder>() {

    class PersonViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView) {

        val tvName: TextView = itemView.findViewById(R.id.tvName)
        val btnPresent: Button = itemView.findViewById(R.id.btnPresent)
        val btnAbsent: Button = itemView.findViewById(R.id.btnAbsent)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PersonViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_person, parent, false)

        return PersonViewHolder(view)
    }

    override fun getItemCount(): Int {
        return persons.size
    }

    override fun onBindViewHolder(
        holder: PersonViewHolder,
        position: Int
    ) {

        val person = persons[position]

        holder.tvName.text = person.name

        when (person.status) {

            "present" -> {
                holder.btnPresent.setBackgroundColor(Color.parseColor("#4CAF50"))
                holder.btnAbsent.setBackgroundColor(Color.parseColor("#BDBDBD"))
            }

            "absent" -> {
                holder.btnAbsent.setBackgroundColor(Color.parseColor("#F44336"))
                holder.btnPresent.setBackgroundColor(Color.parseColor("#BDBDBD"))
            }

            else -> {
                holder.btnPresent.setBackgroundColor(Color.LTGRAY)
                holder.btnAbsent.setBackgroundColor(Color.LTGRAY)
            }
        }

        holder.btnPresent.setOnClickListener {

            person.status = "present"

            notifyItemChanged(position)

            Toast.makeText(
                holder.itemView.context,
                "${person.name} حاضر",
                Toast.LENGTH_SHORT
            ).show()
        }

        holder.btnAbsent.setOnClickListener {

            person.status = "absent"

            notifyItemChanged(position)

            Toast.makeText(
                holder.itemView.context,
                "${person.name} غائب",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}