
package com.example.baladi

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_login)

        val btnRegister = findViewById<Button>(R.id.btnRegister)
        val edtEmail = findViewById<EditText>(R.id.edtEmail)
        val edtPassword = findViewById<EditText>(R.id.edtPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        val db = FirebaseFirestore.getInstance()

        btnRegister.setOnClickListener {

            val intent = Intent(
                this,
                RegisterActivity::class.java
            )

            startActivity(intent)
        }

        btnLogin.setOnClickListener {

            val email = edtEmail.text.toString().trim()
            val password = edtPassword.text.toString()

            if (email.isEmpty() || password.isEmpty()) {

                Toast.makeText(
                    this,
                    "Veuillez remplir tous les champs",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                db.collection("users")
                    .whereEqualTo("email", email)
                    .whereEqualTo("password", password)
                    .get()
                    .addOnSuccessListener { documents ->

                        if (!documents.isEmpty) {

                            val document = documents.documents[0]

                            val adresse = document.getString("adresse") ?: ""

                            Toast.makeText(
                                this,
                                "Connexion réussie",
                                Toast.LENGTH_SHORT
                            ).show()

                            val intent = Intent(
                                this,
                                ListeActivity::class.java
                            )

                            intent.putExtra("adresse", adresse)

                            startActivity(intent)
                            finish()

                        } else {

                            Toast.makeText(
                                this,
                                "Email ou mot de passe incorrect",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
                    .addOnFailureListener {

                        Toast.makeText(
                            this,
                            "Erreur de connexion à Firebase",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
            }
        }
    }
}
