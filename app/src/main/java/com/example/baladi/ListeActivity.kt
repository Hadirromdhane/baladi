
package com.example.baladi

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore

class ListeActivity : AppCompatActivity() {

    private val signalements = ArrayList<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.listeactivity)

        val listSignalements =
            findViewById<ListView>(R.id.listSignalements)

        val btnAjouter =
            findViewById<Button>(R.id.btnAjouter)

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            signalements
        )

        listSignalements.adapter = adapter

        // Bouton Ajouter
        btnAjouter.setOnClickListener {
            val intent = Intent(
                this,
                AjouterSignalementActivity::class.java
            )
            startActivity(intent)
        }

        // Récupérer les signalements depuis Firebase
        val db = Firebase.firestore

        db.collection("signalements")
            .get()
            .addOnSuccessListener { documents ->

                signalements.clear()

                for (doc in documents) {

                    val type = doc.get("type").toString()
                    val adresse = doc.get("adresse").toString()
                    val description = doc.get("description").toString()
                    val date = doc.get("date").toString()
                    val gouvernorat = doc.get("gouvernorat").toString()
                    val statut = doc.getString("statut") ?: "En attente"
                    signalements.add(
                        "Type : $type" +
                                "\nGouvernorat : $gouvernorat" +
                                "\nAdresse : $adresse" +
                                "\nDescription : $description" +
                                "\nDate : $date"+
                                "\nStatut : $statut"

                    )
                }

                adapter.notifyDataSetChanged()
            }
            .addOnFailureListener { exception ->
                Toast.makeText(
                    this,
                    "Erreur : ${exception.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
    }

    // Afficher le menu
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        super.onCreateOptionsMenu(menu)
        menuInflater.inflate(R.menu.option, menu)
        return true
    }

    // Gérer les choix du menu
    override fun onOptionsItemSelected(item: MenuItem): Boolean {

        super.onOptionsItemSelected(item)

        when (item.itemId) {

            R.id.action_deconnexion -> {
                Toast.makeText(
                    this,
                    "Déconnexion réussie",
                    Toast.LENGTH_LONG
                ).show()

                startActivity(
                    Intent(this, LoginActivity::class.java)
                )

                finish()
            }

            R.id.aboutus -> {
                Toast.makeText(
                    this,
                    "Bienvenue dans l'application Baladi",
                    Toast.LENGTH_LONG
                ).show()
            }
        }

        return true
    }
}
