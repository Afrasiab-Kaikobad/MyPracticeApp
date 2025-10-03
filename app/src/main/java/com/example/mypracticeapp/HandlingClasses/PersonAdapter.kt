package com.example.mypracticeapp.HandlingClasses

import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.example.mypracticeapp.R
import com.example.mypracticeapp.ShowPerson

class PersonAdapter(val context: Context,val dataList: MutableList<Person>): RecyclerView.Adapter<PersonAdapter.PersonViewHolder>()
{
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PersonViewHolder {
        val view = LayoutInflater.from(context).
        inflate(R.layout.recycler_view_item_design_01,parent,false)
        return PersonViewHolder(view)
    }

    override fun onBindViewHolder(
        view: PersonViewHolder,
        position: Int
    ) {
        val person = dataList[position]
        view.nameTextView.text = person.name
        view.imageView.setImageURI(person.imageUri)
        val genderWithFather = if(person.gender) "son of ${person.fatherName}" else {"daugter of ${person.fatherName}"}
        view.genderFatherTextView.text = genderWithFather


        view.cardview.setOnClickListener {
            val intent = Intent(context, ShowPerson::class.java)
            intent.putExtra("Index",position)
            context.startActivity(intent)
        }


    }

    override fun getItemCount(): Int {
        return dataList.size
    }


    class PersonViewHolder(itemView: View): RecyclerView.ViewHolder(itemView) {
        val nameTextView = itemView.findViewById<TextView>(R.id.nameTextView)
        val genderFatherTextView = itemView.findViewById<TextView>(R.id.genderFatherTextView)
        val provinceTextView = itemView.findViewById<TextView>(R.id.provinceTextView)
        val cardview = itemView.findViewById<CardView>(R.id.card_view)
        val imageView = itemView.findViewById<ImageView>(R.id.imageView)
        val checkbox = itemView.findViewById<CheckBox>(R.id.ok)

    }
}