package vcmsa.ci.mymealsuggestionapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val timeInput = findViewById<EditText>(R.id.edtTime)
        val txtDisplay = findViewById<TextView>(R.id.txtDisplay)
        val suggestionButton = findViewById<Button>(R.id.btnCalculate)
        val btnClear = findViewById<Button>(R.id.btnClear)

        suggestionButton.setOnClickListener{
            val time = timeInput.text.toString().toIntOrNull()
            val timeText = timeInput.text.toString()


            if(timeText.isEmpty()) {
                timeInput.error = "Please enter a time!" //the user must  enter a time
                return@setOnClickListener
            }

            if (time in 0..22){
                val mealSuggestion = when (time) {
                    in 7..8 -> "Cereal"
                    in 10..12 -> "Any fruit of your choice"
                    in 13..16 -> "chicken and mayo sandwich"
                    in 17..18 -> "Cake"
                    in 18..20 -> "Pap and wors"
                    in 20..22 -> "Ice cream"
                    else -> "Just have a glass of juice"
                }
                txtDisplay.text = "Meal Suggestion: $mealSuggestion" //please display  what the user will eat based on the time

            }else {
                txtDisplay.text = "Please enter a valid time(0-22)"

            }
        }
        btnClear.setOnClickListener {
            txtDisplay.text = ""
            timeInput.setText("")
        }




        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }





    }
