package com.example.mypracticeapp

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mypracticeapp.HandlingClasses.Person
import com.example.mypracticeapp.HandlingClasses.PersonAdapter

class RecyclerViewActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_recycler_view)


        val recyclerView = findViewById<RecyclerView>(R.id.rv1)
        recyclerView.layoutManager = LinearLayoutManager(this)
//        recyclerView.layoutManager = GridLayoutManager(this,3)
//        var personData = mutableListOf<Person>()
//        personData.add(Person("Ahtesham","Badshah Khan","Sindh",true,listOf("Android","Kotlin")))
//        personData.add(Person("Ahtesham","Badshah Khan","Sindh",true,listOf("Android","Kotlin")))
//        personData.add(Person("Ahtesham","Badshah Khan","Sindh",true,listOf("Android","Kotlin")))
//        personData.add(Person("Ahtesham","Badshah Khan","Sindh",true,listOf("Android","Kotlin")))
//        personData.add(Person("Ahtesham","Badshah Khan","Sindh",true,listOf("Android","Kotlin")))
//        personData.add(Person("Ahtesham","Badshah Khan","Sindh",true,listOf("Android","Kotlin")))
//        personData.add(Person("Ahtesham","Badshah Khan","Sindh",true,listOf("Android","Kotlin")))
//        personData.add(Person("Ahtesham","Badshah Khan","Sindh",true,listOf("Android","Kotlin")))
//        personData.add(Person("Ahtesham","Badshah Khan","Sindh",true,listOf("Android","Kotlin")))
//        personData.add(Person("Ahtesham","Badshah Khan","Sindh",true,listOf("Android","Kotlin")))
//        personData.add(Person("Ahtesham","Badshah Khan","Sindh",true,listOf("Android","Kotlin")))
//        personData.add(Person("Ahtesham","Badshah Khan","Sindh",true,listOf("Android","Kotlin")))
//        personData.add(Person("Ahtesham","Badshah Khan","Sindh",true,listOf("Android","Kotlin")))
//        personData.add(Person("Ahtesham","Badshah Khan","Sindh",true,listOf("Android","Kotlin")))
//        personData.add(Person("Ahtesham","Badshah Khan","Sindh",true,listOf("Android","Kotlin")))


        val personAdapter = PersonAdapter(this, MySharedData.personData )
        recyclerView.adapter = personAdapter
        findViewById<Button>(R.id.btnBack).setOnClickListener { onBackPressedDispatcher.onBackPressed() }
    }

}