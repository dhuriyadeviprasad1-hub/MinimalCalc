package com.allenhouse.devidhuriyacalculator

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.math.pow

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

        val bttn0 = findViewById<com.google.android.material.button.MaterialButton>(R.id.bttn0)
        val bttn1 = findViewById<com.google.android.material.button.MaterialButton>(R.id.bttn1)
        val bttn2 = findViewById<com.google.android.material.button.MaterialButton>(R.id.bttn2)
        val bttn3 = findViewById<com.google.android.material.button.MaterialButton>(R.id.bttn3)
        val bttn4 = findViewById<com.google.android.material.button.MaterialButton>(R.id.bttn4)
        val bttn5 = findViewById<com.google.android.material.button.MaterialButton>(R.id.bttn5)
        val bttn6 = findViewById<com.google.android.material.button.MaterialButton>(R.id.bttn6)
        val bttn7 = findViewById<com.google.android.material.button.MaterialButton>(R.id.bttn7)
        val bttn8 = findViewById<com.google.android.material.button.MaterialButton>(R.id.bttn8)
        val bttn9 = findViewById<com.google.android.material.button.MaterialButton>(R.id.bttn9)

        val additionbttn = findViewById<com.google.android.material.button.MaterialButton>(R.id.additionbttn)
        val subtractionbttn = findViewById<com.google.android.material.button.MaterialButton>(R.id.subractionbttn)
        val multiplicationbttn = findViewById<com.google.android.material.button.MaterialButton>(R.id.multiplicationbttn)
        val divisionbttn = findViewById<com.google.android.material.button.MaterialButton>(R.id.divisionbttn)

        val clearbttn = findViewById<com.google.android.material.button.MaterialButton>(R.id.clearbttn)
        val deletebttn = findViewById<com.google.android.material.button.MaterialButton>(R.id.deletebttn)
        val equaltobttn = findViewById<com.google.android.material.button.MaterialButton>(R.id.equaltobttn)

        val powerbttn = findViewById<com.google.android.material.button.MaterialButton>(R.id.powerbttn)
        val pointbttn = findViewById<com.google.android.material.button.MaterialButton>(R.id.bttnpoint)

        val display = findViewById<TextView>(R.id.textView)
        val ongoingdisplay = findViewById<TextView>(R.id.Ongoing)

        var firstNumber = 0.0
        var secondnumber = 0.0
        var thirdnumber = 0.0
        var opr = " "

        bttn0.setOnClickListener {
            if(display.text.toString() == "0")
            {
                display.text = ""
            }
            if(display.text == "Error")
            {
                display.text = ""
            }
            display.text = display.text.toString() + 0
        }

        bttn1.setOnClickListener {
            if(display.text.toString() == "0")
            {
                display.text = ""
            }
            if(display.text == "Error")
            {
                display.text = ""
            }
            display.text = display.text.toString() + 1
        }

        bttn2.setOnClickListener {
            if(display.text.toString() == "0")
            {
                display.text = ""
            }
            if(display.text == "Error")
            {
                display.text = ""
            }
            display.text = display.text.toString() + 2
        }

        bttn3.setOnClickListener {
            if(display.text.toString() == "0")
            {
                display.text = ""
            }
            if(display.text == "Error")
            {
                display.text = ""
            }
            display.text = display.text.toString() + 3
        }

        bttn4.setOnClickListener {
            if(display.text.toString() == "0")
            {
                display.text = ""
            }
            if(display.text == "Error")
            {
                display.text = ""
            }
            display.text = display.text.toString() + 4
        }

        bttn5.setOnClickListener {
            if(display.text.toString() == "0")
            {
                display.text = ""
            }
            if(display.text == "Error")
            {
                display.text = ""
            }
            display.text = display.text.toString() + 5
        }

        bttn6.setOnClickListener {
            if(display.text.toString() == "0")
            {
                display.text = ""
            }
            if(display.text == "Error")
            {
                display.text = ""
            }
            display.text = display.text.toString() + 6
        }

        bttn7.setOnClickListener {
            if(display.text.toString() == "0")
            {
                display.text = ""
            }
            if(display.text == "Error")
            {
                display.text = ""
            }
            display.text = display.text.toString() + 7
        }

        bttn8.setOnClickListener {
            if(display.text.toString() == "0")
            {
                display.text = ""
            }
            if(display.text == "Error")
            {
                display.text = ""
            }
            display.text = display.text.toString() + 8
        }

        bttn9.setOnClickListener {
            if(display.text.toString() == "0")
            {
                display.text = ""
            }
            if(display.text == "Error")
            {
                display.text = ""
            }
            display.text = display.text.toString() + 9
        }

        clearbttn.setOnClickListener {
            display.text = ""
            ongoingdisplay.text = ""
            firstNumber = 0.0
            secondnumber = 0.0
            thirdnumber = 0.0
            opr = " "
        }

        deletebttn.setOnClickListener {

            val currentText = display.text.toString()

            if(display.text == "Error")
            {
                display.text = ""
                return@setOnClickListener
            }

            if(currentText.isNotEmpty())
            {
                display.text = currentText.dropLast(1)
            }

        }

        pointbttn.setOnClickListener {
            if(display.text.contains("."))
            {
                return@setOnClickListener
            }
            if(display.text == "Error")
            {
                display.text = ""
                return@setOnClickListener
            }
            display.text = display.text.toString() + "."
        }


        additionbttn.setOnClickListener {

            if(display.text.isEmpty())
            {
                return@setOnClickListener
            }
            if(display.text.endsWith("."))
            {
                return@setOnClickListener
            }
            if(display.text == "Error")
            {
                display.text = ""
                return@setOnClickListener
            }


                firstNumber = display.text.toString().toDouble()
                opr = "+"

            if(firstNumber.toString().endsWith(".0"))
            {
                ongoingdisplay.text = firstNumber.toInt().toString() + opr
            }
            else
            {
                ongoingdisplay.text = firstNumber.toString() + opr
            }
                display.text = ""

        }

        subtractionbttn.setOnClickListener {

            if(display.text.isEmpty())
            {
                return@setOnClickListener
            }

            if(display.text.endsWith("."))
            {
                return@setOnClickListener
            }
            if(display.text == "Error")
            {
                display.text = ""
                return@setOnClickListener
            }


            firstNumber = display.text.toString().toDouble()
            opr = "-"

            if(firstNumber.toString().endsWith(".0"))
            {
                ongoingdisplay.text = firstNumber.toInt().toString() + opr
            }
            else
            {
                ongoingdisplay.text = firstNumber.toString() + opr
            }
            display.text = ""
        }

        multiplicationbttn.setOnClickListener {
            if(display.text.isEmpty())
            {
                return@setOnClickListener
            }

            if(display.text.endsWith("."))
            {
                return@setOnClickListener
            }
            if(display.text == "Error")
            {
                display.text = ""
                return@setOnClickListener
            }


            firstNumber = display.text.toString().toDouble()
            opr = "*"

            if(firstNumber.toString().endsWith(".0"))
            {
                ongoingdisplay.text = firstNumber.toInt().toString() + opr
            }
            else
            {
                ongoingdisplay.text = firstNumber.toString() + opr
            }
            display.text = ""
        }

        divisionbttn.setOnClickListener {
            if(display.text.isEmpty())
            {
                return@setOnClickListener
            }

            if(display.text.endsWith("."))
            {
                return@setOnClickListener
            }
            if(display.text == "Error")
            {
                display.text = ""
                return@setOnClickListener
            }


            firstNumber = display.text.toString().toDouble()
            opr = "/"

            if(firstNumber.toString().endsWith(".0"))
            {
                ongoingdisplay.text = firstNumber.toInt().toString() + opr
            }
            else
            {
                ongoingdisplay.text = firstNumber.toString() + opr
            }
            display.text = ""
        }

        powerbttn.setOnClickListener {

            if(display.text.isEmpty())
            {
                return@setOnClickListener
            }

            if(display.text.endsWith("."))
            {
                return@setOnClickListener
            }
            if(display.text == "Error")
            {
                display.text = ""
                return@setOnClickListener
            }

            firstNumber = display.text.toString().toDouble()
            opr = "^"

            if(firstNumber.toString().endsWith(".0"))
            {
                ongoingdisplay.text = firstNumber.toInt().toString() + opr
            }
            else
            {
                ongoingdisplay.text = firstNumber.toString() + opr
            }

            display.text = ""
        }



        equaltobttn.setOnClickListener {

            if(display.text.isEmpty())
            {
                return@setOnClickListener
            }
            if(display.text == "Error")
            {
                return@setOnClickListener
            }
            if(display.text == ".")
            {
                return@setOnClickListener
            }

            secondnumber = display.text.toString().toDouble()

            if(opr.equals("+"))
            {
                if(secondnumber.toString().endsWith(".0"))
                {
                    ongoingdisplay.text = ongoingdisplay.text.toString() + secondnumber.toInt().toString()
                }
                else
                {
                    ongoingdisplay.text = ongoingdisplay.text.toString()  + secondnumber.toString()
                }


                thirdnumber = firstNumber + secondnumber


                if(thirdnumber.toString().endsWith(".0"))
                {
                    display.text = thirdnumber.toInt().toString()
                }
                else
                {
                    display.text = thirdnumber.toString()
                }

                opr = ""

            }

            if(opr.equals("-"))
            {
                if(secondnumber.toString().endsWith(".0"))
                {
                    ongoingdisplay.text = ongoingdisplay.text.toString() + secondnumber.toInt().toString()
                }
                else
                {
                    ongoingdisplay.text = ongoingdisplay.text.toString()  + secondnumber.toString()
                }


                thirdnumber = firstNumber - secondnumber


                if(thirdnumber.toString().endsWith(".0"))
                {
                    display.text = thirdnumber.toInt().toString()
                }
                else
                {
                    display.text = thirdnumber.toString()
                }

                opr = ""
            }

            if(opr.equals("*"))
            {
                if(secondnumber.toString().endsWith(".0"))
                {
                    ongoingdisplay.text = ongoingdisplay.text.toString() + secondnumber.toInt().toString()
                }
                else
                {
                    ongoingdisplay.text = ongoingdisplay.text.toString()  + secondnumber.toString()
                }


                thirdnumber = firstNumber * secondnumber


                if(thirdnumber.toString().endsWith(".0"))
                {
                    display.text = thirdnumber.toInt().toString()
                }
                else
                {
                    display.text = thirdnumber.toString()
                }

                opr = ""
            }

            if(opr.equals("/"))
            {
                if(secondnumber == 0.0)
                {
                    display.text = "Error"
                    ongoingdisplay.text = ""

                    firstNumber = 0.0
                    secondnumber = 0.0
                    thirdnumber = 0.0
                    opr = ""

                    return@setOnClickListener
                }

                if(secondnumber.toString().endsWith(".0"))
                {
                    ongoingdisplay.text = ongoingdisplay.text.toString() + secondnumber.toInt().toString()
                }
                else
                {
                    ongoingdisplay.text = ongoingdisplay.text.toString()  + secondnumber.toString()
                }


                thirdnumber = firstNumber / secondnumber


                if(thirdnumber.toString().endsWith(".0"))
                {
                    display.text = thirdnumber.toInt().toString()
                }
                else
                {
                    display.text = thirdnumber.toString()
                }

                opr = ""
            }

            if(opr.equals("^"))
            {
                if(secondnumber.toString().endsWith(".0"))
                {
                    ongoingdisplay.text =
                        ongoingdisplay.text.toString() + secondnumber.toInt().toString()
                }
                else
                {
                    ongoingdisplay.text =
                        ongoingdisplay.text.toString() + secondnumber.toString()
                }

                thirdnumber = firstNumber.pow(secondnumber)

                if(thirdnumber.toString().endsWith(".0"))
                {
                    display.text = thirdnumber.toInt().toString()
                }
                else
                {
                    display.text = thirdnumber.toString()
                }

                opr = ""
            }

        }

    }
}