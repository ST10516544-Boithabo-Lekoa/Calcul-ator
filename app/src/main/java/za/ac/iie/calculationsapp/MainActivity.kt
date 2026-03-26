package za.ac.iie.calculationsapp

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
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val numb1 = findViewById<EditText>(R.id.number1)
        val numb2 = findViewById<EditText>(R.id.editTextNumber3)
        val btnadditions = findViewById<Button>(R.id.add)

        val btnsubtraction = findViewById<Button>(R.id.sub)
        val btnmultiply = findViewById<Button>(R.id.multiply)
        val btnDivide = findViewById<Button>(R.id.Divide)

        val Results = findViewById<TextView>(R.id.results)



      btnadditions.setOnClickListener {
          val numb1 = numb1.text.toString().toInt()
          val numb2 = numb2.text.toString().toInt()
          val output = numb1 + numb2

          Results.text = "the result is " + output
      }
        btnsubtraction.setOnClickListener{
            val numb1 = numb1.text.toString().toInt()
            val numb2 = numb2.text.toString().toInt()
            val difference = numb1 - numb2
            Results.text = "the result is " + difference
        }

        btnmultiply.setOnClickListener{
            val numb1 = numb1.text.toString().toInt()
            val numb2 = numb2.text.toString().toInt()
            val product = numb1 * numb2
            Results.text = "the result is " + product

        }
        btnDivide.setOnClickListener{
            val numb1 = numb1.text.toString().toInt()
            val numb2 = numb2.text.toString().toInt()
            val divident = numb1 / numb2
            Results.text = "the result is " + divident
        }

    }

}