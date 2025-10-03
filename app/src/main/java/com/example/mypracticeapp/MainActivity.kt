package com.example.mypracticeapp

import android.app.DatePickerDialog
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.util.Log
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CheckBox
import android.widget.DatePicker
import android.widget.EditText
import android.widget.ImageButton
import android.widget.ListView
import android.widget.RadioButton
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.mypracticeapp.HandlingClasses.Person
import com.github.dhaval2404.imagepicker.ImagePicker
import java.util.Calendar

object MySharedData{
    var personData = mutableListOf<Person>()
}
class MainActivity : AppCompatActivity() {

    lateinit var provinceSpinner: Spinner
    lateinit var personImageButton: ImageButton
    lateinit var addButton: Button

    var imageUri:Uri? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val provincesData = listOf<String>("PUNJAB","SINDH","KASHMIR","BALOCHISTAN","KHYBER PAKHTOON KHAWA")
        provinceSpinner = findViewById<Spinner>(R.id.spinner)
        val provinceAdapter = ArrayAdapter(
            this,
            androidx.appcompat.R.layout.support_simple_spinner_dropdown_item,
            provincesData)
        provinceSpinner.adapter = provinceAdapter
        val nextButton = findViewById<Button>(R.id.btnNext)
        nextButton.setOnClickListener {
            val nextActivity = Intent(this, RecyclerViewActivity::class.java)
            startActivity(nextActivity)
        }

        personImageButton = findViewById<ImageButton>(R.id.btnuserimage)
        personImageButton.setOnClickListener {
            ImagePicker.with(this)
//                .crop()	    			//Crop image(Optional), Check Customization for more option
//                .compress(1024)			//Final image size will be less than 1 MB(Optional)
                .maxResultSize(1080, 1080)	//Final image resolution will be less than 1080 x 1080(Optional)
                .start()
        }

        val androidCheckBox = findViewById<CheckBox>(R.id.androidCB)
        val kotlinCheckBox = findViewById<CheckBox>(R.id.kotlinCB)
        val javaCheckBox = findViewById<CheckBox>(R.id.javaCB)

        addButton = findViewById<Button>(R.id.btnAdd)
        addButton.setOnClickListener {
            val name = findViewById<EditText>(R.id.nameET).text.toString()
            val father = findViewById<EditText>(R.id.fathernameET).text.toString()
            val province = provincesData[provinceSpinner.selectedItemPosition]
            val isMale = findViewById<RadioButton>(R.id.maleRB).isChecked
            var favouriteList = mutableListOf<String>()
            if(androidCheckBox.isChecked){

                favouriteList.add("Android")
            }
            if(kotlinCheckBox.isChecked){

                favouriteList.add("Kotlin")
            }
            if(javaCheckBox.isChecked){

                favouriteList.add("Java")
            }
            Toast.makeText(applicationContext, imageUri.toString(), Toast.LENGTH_LONG).show()
            val person = Person(name, father, province, isMale,favouriteList ,imageUri)
            MySharedData.personData.add(person)
        }
    }
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        imageUri = data?.data
        personImageButton.setImageURI(imageUri)


    }
}


