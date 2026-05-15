package com.example.kutirakushala

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore

class AddProductActivity : AppCompatActivity() {

    private lateinit var firestore: FirebaseFirestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_product)

        firestore = FirebaseFirestore.getInstance()

        val productName = findViewById<EditText>(R.id.productNameEt)
        val productDescription = findViewById<EditText>(R.id.productDescriptionEt)
        val productPrice = findViewById<EditText>(R.id.productPriceEt)
        val uploadBtn = findViewById<Button>(R.id.uploadBtn)

        uploadBtn.setOnClickListener {

            val product = hashMapOf(
                "name" to productName.text.toString(),
                "description" to productDescription.text.toString(),
                "price" to productPrice.text.toString()
            )

            firestore.collection("products")
                .add(product)
                .addOnSuccessListener {

                    Toast.makeText(
                        this,
                        "Product Added",
                        Toast.LENGTH_SHORT
                    ).show()
                }
        }
    }
}