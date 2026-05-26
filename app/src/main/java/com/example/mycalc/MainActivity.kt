package com.example.mycalc

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var resultTextView: TextView
    private lateinit var previousCalculationTextView: TextView

    private var firstNumber = 0.0
    private var operation = ""
    private var isNewOperation = true


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        resultTextView = findViewById(R.id.textView2)
        previousCalculationTextView = findViewById(R.id.textView)

        val btn0 = findViewById<Button>(R.id.num0)
        val btn1 = findViewById<Button>(R.id.num1)
        val btn2 = findViewById<Button>(R.id.num2)
        val btn3 = findViewById<Button>(R.id.num3)
        val btn4 = findViewById<Button>(R.id.num4)
        val btn5 = findViewById<Button>(R.id.num5)
        val btn6 = findViewById<Button>(R.id.num6)
        val btn7 = findViewById<Button>(R.id.num7)
        val btn8 = findViewById<Button>(R.id.num8)
        val btn9 = findViewById<Button>(R.id.num9)


//        Number button click listners
        btn0.setOnClickListener { appendNumber( "0") }
        btn1.setOnClickListener { appendNumber( "1") }
        btn2.setOnClickListener { appendNumber( "2") }
        btn3.setOnClickListener { appendNumber( "3") }
        btn4.setOnClickListener { appendNumber( "4") }
        btn5.setOnClickListener { appendNumber( "5") }
        btn6.setOnClickListener { appendNumber( "6") }
        btn7.setOnClickListener { appendNumber( "7") }
        btn8.setOnClickListener { appendNumber( "8") }
        btn9.setOnClickListener { appendNumber( "9") }




        val add:Button = findViewById(R.id.plus)
        val sub:Button = findViewById(R.id.subtract)
        val mul:Button = findViewById(R.id.multiply)
        val div:Button = findViewById(R.id.divbtn)

//        Click Listners

        add.setOnClickListener { setOperation("+") }
        sub.setOnClickListener { setOperation("-") }
        mul.setOnClickListener { setOperation("x") }
        div.setOnClickListener { setOperation("÷") }


        val equal:Button = findViewById(R.id.equal)
        val clear:Button = findViewById(R.id.clearbtn)
        val back:Button = findViewById(R.id.btnback)

//        Click Listners

        equal.setOnClickListener { calculateResult() }
        clear.setOnClickListener { clearCalculator() }
        back.setOnClickListener { deleteNum() }


        val dot:Button = findViewById(R.id.dot)
        val percent:Button = findViewById(R.id.modbtn)

        //        click listner
        dot.setOnClickListener { appendNumber( ".") }
        percent.setOnClickListener { setOperation("%") }


    }

    private fun deleteNum(){
        if(resultTextView.text.isNotEmpty() && resultTextView.text != "0.0" && resultTextView.text != "Error"){
            resultTextView.text = resultTextView.text.dropLast(1)
        }
        else{
            Toast.makeText(this, "Invalid Operation", Toast.LENGTH_SHORT).show()
        }
    }

    private fun clearCalculator() {
        firstNumber = 0.0
        operation = ""
        isNewOperation = true
        resultTextView.text = "0.0"
        previousCalculationTextView.text = ""
    }

    private fun calculateResult(){
        try {
            val secondNumber = resultTextView.text.toString().toDouble()
            val result = when (operation) {
                "+" -> firstNumber + secondNumber
                "-" -> firstNumber - secondNumber
                "x" -> firstNumber * secondNumber
                "÷" -> firstNumber / secondNumber
                "%" -> firstNumber % secondNumber
                else -> secondNumber
            }
            previousCalculationTextView.text = "$firstNumber $operation $secondNumber"
            resultTextView.text = result.toString()
            isNewOperation = true
        }
        catch (e: Exception){
            resultTextView.text = "Error"
        }
    }


    private fun setOperation(operator: String) {
        firstNumber = resultTextView.text.toString().toDouble()
        operation = operator
        isNewOperation = true
        previousCalculationTextView.text = "$firstNumber $operation"
        resultTextView.text="0.0"
    }


    private fun appendNumber(number: String) {
        if(isNewOperation){
            resultTextView.text = number
            isNewOperation = false
        }
        else{
            resultTextView.text = "${resultTextView.text}$number"
        }
    }
}