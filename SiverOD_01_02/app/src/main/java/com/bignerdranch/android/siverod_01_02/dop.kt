package com.bignerdranch.android.siverod_01_02

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView

class dop : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dop)
        val shapeText:TextView=findViewById(R.id.text)
        val shapeName=intent.getStringExtra("shape")?:"Фигура не выбрана"
        shapeText.text="$shapeName"
    }
}