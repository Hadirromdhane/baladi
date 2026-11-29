
package com.example.baladi

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import com.google.firebase.firestore.FirebaseFirestore


class AjouterSignalementActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.ajouter_signalement_activity);        val db = FirebaseFirestore.getInstance()

        val spType = findViewById<Spinner>(R.id.spType)
        val spGouvernorat = findViewById<Spinner>(R.id.spGouvernorat)
        val edtAdresse = findViewById<EditText>(R.id.edtAdresse)
        val edtDescription = findViewById<EditText>(R.id.edtDescription)
        val btnEnvoyer = findViewById<Button>(R.id.btnEnvoyer)

        val types = arrayListOf(

        "Trou dans la route",
        "Poubelle pleine",
        "Déchets dans la rue",
        "Fuite d'eau",
        "Route cassée",
        "Trottoir cassé",
        "Arbre tombé",
        "Feu cassé",
        "Panneau cassé",

        )

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, types)


        spType.adapter = adapter


        val gouvernorats = arrayListOf(
            "Tunis",
            "Ariana",
            "Ben Arous",
            "Manouba",
            "Nabeul",
            "Zaghouan",
            "Bizerte",
            "Béja",
            "Jendouba",
            "Le Kef",
            "Siliana",
            "Sousse",
            "Monastir",
            "Mahdia",
            "Sfax",
            "Kairouan",
            "Kasserine",
            "Sidi Bouzid",
            "Gabès",
            "Médenine",
            "Tataouine",
            "Gafsa",
            "Tozeur",
            "Kébili"
        )

        val adapterGouvernorat = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            gouvernorats
        )
        adapterGouvernorat.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )
        spGouvernorat.adapter = adapterGouvernorat


        btnEnvoyer.setOnClickListener {

            Toast.makeText(this, "Bouton Envoyer cliqué", Toast.LENGTH_SHORT).show()

            val type = spType.selectedItem.toString()
            val adresse = edtAdresse.text.toString().trim()
            val description = edtDescription.text.toString().trim()
            val gouvernorat = spGouvernorat.selectedItem.toString()

            if (adresse.isEmpty() || description.isEmpty()) {
                Toast.makeText(
                    this,
                    "Veuillez remplir tous les champs",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                val date = SimpleDateFormat(
                    "dd/MM/yyyy",
                    Locale.getDefault()
                ).format(Date())

                val signalement = hashMapOf(
                    "type" to type,
                    "adresse" to adresse,
                    "description" to description,
                    "gouvernorat" to gouvernorat,
                    "date" to date,
                    "statut" to "En attente"
                )

                db.collection("signalements")
                    .add(signalement)
                    .addOnSuccessListener { documentReference ->

                        Toast.makeText(
                            this,
                            "Signalement ajouté avec succès !",
                            Toast.LENGTH_LONG
                        ).show()

                        android.util.Log.d(
                            "BALADI",
                            "Document ajouté : ${documentReference.id}"
                        )

                        val intent = Intent()
                        intent.putExtra("type", type)
                        intent.putExtra("adresse", adresse)
                        intent.putExtra("description", description)
                        intent.putExtra("date", date)
                        intent.putExtra("gouvernorat", gouvernorat)

                        setResult(RESULT_OK, intent)
                        finish()
                    }
                    .addOnFailureListener { exception ->

                        android.util.Log.e(
                            "BALADI",
                            "Erreur Firestore",
                            exception
                        )

                        Toast.makeText(
                            this,
                            "Erreur : ${exception.message}",
                            Toast.LENGTH_LONG
                        ).show()
                    }
            }
        }
    }
    }


