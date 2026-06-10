package com.example.campsitecommanderapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class MainScreen : AppCompatActivity() {
    lateinit var txtItemName : EditText
    lateinit var txtCategory : EditText
    lateinit var txtQuantity : EditText
    lateinit var txtComments : EditText
    lateinit var txtTotalItems : TextView
    lateinit var btnAddGear : Button
    lateinit var btnViewChecklist : Button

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
        setContentView(R.layout.activity_main_screen)
        txtItemName = findViewById(R.id.txtItemName)
        txtCategory = findViewById(R.id.txtCategory)
        txtQuantity = findViewById(R.id.txtQuantity)
        txtComments = findViewById(R.id.txtComments)
        txtTotalItems = findViewById(R.id.txtTotalItems)
        btnAddGear = findViewById(R.id.btnAddGear)
        btnViewChecklist = findViewById(R.id.btnViewChecklist)

        var total = 0

        for (i in quantities) {

        }
        btnAddGear.text = "Total items packed: $total"
        if (txtItemName.text.isEmpty()||
            txtCategory.text.isEmpty() ||
            txtQuantity.text.isEmpty() ||
            txtComments.text.isEmpty()

            ) {
            Toast.makeText(this, "Complete all fields", Toast.LENGTH_SHORT).show()

        } else {
            Toast.makeText(this,"Gear added", Toast.LENGTH_SHORT).show()
            txtItemName.text.clear()
            txtCategory.text.clear()
            txtQuantity.text.clear()
            txtComments.text.clear()

        }
        btnViewChecklist.setOnClickListener {
            val intent = Intent(this, DetailedViewScreen::class.java)
            startActivity(intent)
        }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.txtTitle)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}