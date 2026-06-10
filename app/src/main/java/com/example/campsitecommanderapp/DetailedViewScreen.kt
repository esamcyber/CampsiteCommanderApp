package com.example.campsitecommanderapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DetailedViewScreen : AppCompatActivity() {
    lateinit var btnDisplayGear : Button
    lateinit var btnBack : Button
    lateinit var txtDetails : Button

    var itemNames = arrayOf(
        "Tent",
        "Marshmallows",
        "Flashlight"
    )
    var categories = arrayOf(
        "Shelter",
        "Food",
        "Safety"
    )
    var quantities = arrayOf(
        1,
        3,
        2
    )
    var comments = arrayOf(
        "4-person waterproof",
        "For S'mores(Mega size)",
        "Check batteries(AA)"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detailed_view_screen)
        btnDisplayGear = findViewById(R.id.btnDisplayGear)
        btnBack = findViewById(R.id.btnBack)
        txtDetails = findViewById(R.id.txtDetails)

        btnDisplayGear.setOnClickListener {
            var output = ""
            for (i in itemNames.indices){
                output +=
                    "Item: ${itemNames[i]}\n"+
                            "Category: ${categories[i]}\n"+
                            "Quantity: ${quantities[i]}\n" +
                            "Comments: ${comments}"

            }
            txtDetails.setOnClickListener {
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
            }
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.txtTitle)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}