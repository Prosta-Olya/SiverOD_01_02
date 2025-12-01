package com.bignerdranch.android.siverod_01_02

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.Spinner

class SecondActivity : AppCompatActivity() {
    private lateinit var img: ImageView
    private lateinit var spinner: Spinner
    private val shapes = arrayOf("круг","треугольник")
    private val shapesDrawable = arrayOf("choice1","choice2")
    private var selectedShape = "Круг"
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)
        img=findViewById(R.id.img)
        spinner=findViewById(R.id.spinner)
        val adapter = ArrayAdapter(this,android.R.layout.simple_spinner_item,shapes)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter=adapter
        spinner.onItemSelectedListener=object : AdapterView.OnItemSelectedListener{
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                selectedShape=shapes[position]
                showShape(shapesDrawable[position],shapes[position])
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
                selectedShape = "Круг"
               img.visibility=View.INVISIBLE
            }
        }
    }
    private fun showShape(shapeType:String, shapeName:String){
        val resoursedId=resources.getIdentifier(shapeType,"drawable",packageName)
        if(resoursedId!=0){
            img.setImageResource(resoursedId)
            img.visibility=View.VISIBLE
        }
    }

    fun result(view: View) {
        val intent = Intent(this,dop::class.java)
        intent.putExtra("shape",selectedShape)
        startActivity(intent)
    }
}