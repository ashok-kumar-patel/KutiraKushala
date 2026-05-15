package com.example.kutirakushala

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class CompanyRegistrationActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_company_registration)

        val nextBtn = findViewById<Button>(R.id.nextBtn)

        nextBtn.setOnClickListener {
            val sharedPref = getSharedPreferences("KutiraApp", MODE_PRIVATE)

            sharedPref.edit()
                .putBoolean("isCompanyRegistered", true)
                .apply()

            startActivity(
                Intent(this, DashboardActivity::class.java)
            )
        }
    }
}