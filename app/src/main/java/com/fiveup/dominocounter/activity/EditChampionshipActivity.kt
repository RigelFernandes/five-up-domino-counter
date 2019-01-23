package com.fiveup.dominocounter.activity

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import android.support.design.widget.Snackbar
import android.widget.EditText
import android.widget.Toast
import com.fiveup.dominocounter.R
import com.fiveup.dominocounter.config.ConfiguracaoFirebase
import com.fiveup.dominocounter.help.Base64Custom
import com.google.firebase.database.FirebaseDatabase
import kotlinx.android.synthetic.main.activity_edit_championship.*

class EditChampionshipActivity : AppCompatActivity() {

    val PREFS_FILENAME = "com.fiveup.dominocounter.prefs"
    var prefs: SharedPreferences? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_championship)

        prefs = this.getSharedPreferences(PREFS_FILENAME, Context.MODE_PRIVATE)

        val nameChampionship = prefs!!.getString("nameChampionship","DEFAULT")

        val keyChampionship = prefs!!.getString("keyChampionship","DEFAULT")

        //val btn_update_championship = findViewById<>(R.id.btn_update_championship)

        val ed_championship_name = findViewById<EditText>(R.id.ed_championship_name)

        ed_championship_name.setText("$nameChampionship")

        Snackbar.make(ed_championship_name, "Manage '${ed_championship_name.text}' championship", Snackbar.LENGTH_LONG)
                .setAction("Action", null).show()

        btn_update_championship.setOnClickListener {
            val ref = FirebaseDatabase.getInstance().getReference("championship")
            ref.child("$keyChampionship").child("config").child("nome").setValue("${ed_championship_name.text}")
                    .addOnSuccessListener {
                        val editor = prefs!!.edit()
                        editor.putString("keyChampionship", "$keyChampionship")
                        editor.putString("nameChampionship", "${ed_championship_name.text}")
                        editor.apply()
                    }
                    .addOnSuccessListener {
                        Toast.makeText(this,"Championship '${ed_championship_name.text}' updated :D", Toast.LENGTH_LONG).show()
                        val intent = Intent(this@EditChampionshipActivity,MainActivity::class.java)
                        startActivity(intent)
                    }
        }

        btn_left_championship.setOnClickListener {
            // remove from championship/usuarios/"uid"
            // remove from usuarios/"uid"/championship/"keychampionship"
            // remove from sharedPreferences nameChampionship e keyChampionship
            val user = ConfiguracaoFirebase.getFirebaseAutenticacao().currentUser
            val uid = Base64Custom.codificarBase64(user?.email)

            val ref = FirebaseDatabase.getInstance().getReference("championship/$keyChampionship/usuarios/$uid")
            ref.removeValue()
                    .addOnSuccessListener {
                        val reff = FirebaseDatabase.getInstance().getReference("usuarios/$uid/championship//$keyChampionship")
                        reff.removeValue()
                                .addOnSuccessListener {
                                    val editor = prefs!!.edit()
                                    editor.remove("nameChampionship")
                                    editor.remove("keyChampionship")
                                    editor.commit()
                                    Toast.makeText(this,"You left '${ed_championship_name.text}' championship. Create another one or ask for someone to invite you to an existing one :D", Toast.LENGTH_LONG).show()
                                    val intent = Intent(this@EditChampionshipActivity,MainActivity::class.java)
                                    startActivity(intent)
                                }
                    }

        }
    }
}
