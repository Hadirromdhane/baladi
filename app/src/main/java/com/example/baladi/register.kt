
package com.example.baladi

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.register)

        val db = FirebaseFirestore.getInstance()

        val edtNom = findViewById<EditText>(R.id.edtNom)
        val edtPrenom = findViewById<EditText>(R.id.edtPrenom)
        val edtEmail = findViewById<EditText>(R.id.edtEmail)
        val edtTel = findViewById<EditText>(R.id.edtTel)
        val edtPassword = findViewById<EditText>(R.id.edtPassword)
        val edtConfirmPassword = findViewById<EditText>(R.id.edtConfirmPassword)

        val btnRegister = findViewById<Button>(R.id.btnRegister)

        btnRegister.setOnClickListener {

            val nom = edtNom.text.toString()
            val prenom = edtPrenom.text.toString()
            val email = edtEmail.text.toString()
            val tel = edtTel.text.toString()
            val password = edtPassword.text.toString()
            val confirmPassword = edtConfirmPassword.text.toString()

            if (nom.isEmpty() || prenom.isEmpty() ||
                email.isEmpty() || tel.isEmpty() ||
                password.isEmpty() || confirmPassword.isEmpty()
            ) {

                Toast.makeText(
                    this,
                    "Veuillez remplir tous les champs",
                    Toast.LENGTH_SHORT
                ).show()

            } else if (password != confirmPassword) {

                Toast.makeText(
                    this,
                    "Les mots de passe ne correspondent pas",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                db.collection("users")
                    .whereEqualTo("email", email)
                    .get()
                    .addOnSuccessListener { documents ->

                        if (!documents.isEmpty) {

                            Toast.makeText(
                                this,
                                "Cet email existe déjà",
                                Toast.LENGTH_SHORT
                            ).show()

                        } else {

                            val user = hashMapOf(
                                "nom" to nom,
                                "prenom" to prenom,
                                "email" to email,
                                "telephone" to tel,
                                "password" to password
                            )

                            db.collection("users")
                                .add(user)
                                .addOnSuccessListener {

                                    Toast.makeText(
                                        this,
                                        "Compte créé avec succès !",
                                        Toast.LENGTH_SHORT
                                    ).show()

                                    val intent = Intent(
                                        this,
                                        LoginActivity::class.java
                                    )

                                    startActivity(intent)
                                    finish()
                                }
                                .addOnFailureListener {

                                    Toast.makeText(
                                        this,
                                        "Erreur lors de la création du compte",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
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
