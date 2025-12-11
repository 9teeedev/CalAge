package com.example.calage

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.time.LocalDate

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        var DayForm : EditText = findViewById(R.id.DayInput)
        var MonthForm : EditText = findViewById(R.id.MonthInput)
        var YearForm : EditText = findViewById(R.id.YearInput)
        var showAge : TextView = findViewById(R.id.showAge)
        var btnCalculate : Button = findViewById(R.id.btnCal)

        btnCalculate.setOnClickListener {
            var DayValue = Integer.parseInt(DayForm.text.toString())
            var MonthValue = Integer.parseInt(MonthForm.text.toString())
            var YearValue = Integer.parseInt(YearForm.text.toString())
            var date = LocalDate.of(YearValue, MonthValue, DayValue)
            var alldate = CalAge(DayValue, MonthValue, YearValue)
            showAge.text = alldate.getAge().toString()
        }
    }
}
class CalAge(var dayInput:Int, var monthInput:Int, var yearInput: Int){
    fun getAge(): Int {
        var age: String = ""
        var today: LocalDate = LocalDate.now()
        var YearValue : Int
        if ((yearInput-543)<today.year){
            YearValue = yearInput
        }
        return age;
    }
}