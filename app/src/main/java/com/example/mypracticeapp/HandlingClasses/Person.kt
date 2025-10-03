package com.example.mypracticeapp.HandlingClasses

import android.net.Uri

data class Person(val name:String, val fatherName:String, val province:String, val gender:Boolean, val favourite:List<String>, val imageUri: Uri?)
