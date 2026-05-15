package com.example.kutirakushala

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val companyBtn = findViewById<Button>(R.id.companyBtn)
        val shoppingBtn = findViewById<Button>(R.id.shoppingBtn)

        companyBtn.setOnClickListener {

            val sharedPref = getSharedPreferences(
                "KutiraApp",
                MODE_PRIVATE
            )

            val isRegistered = sharedPref.getBoolean(
                "isCompanyRegistered",
                false
            )

            if (isRegistered) {

                startActivity(
                    Intent(this, DashboardActivity::class.java)
                )

            } else {

                startActivity(
                    Intent(this, CompanyRegistrationActivity::class.java)
                )
            }
        }

        shoppingBtn.setOnClickListener {

            startActivity(
                Intent(this, ShoppingActivity::class.java)
            )
        }
    }
}