package com.example.kutirakushala

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class DashboardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        val addProductBtn =
            findViewById<Button>(R.id.addProductBtn)

        addProductBtn.setOnClickListener {

            startActivity(
                Intent(this, AddProductActivity::class.java)
            )
        }
    }
}