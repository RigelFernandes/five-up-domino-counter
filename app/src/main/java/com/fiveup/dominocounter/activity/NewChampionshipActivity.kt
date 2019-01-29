package com.fiveup.dominocounter.activity

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.support.design.widget.Snackbar
import android.support.v7.app.AppCompatActivity
import android.util.Log
import android.widget.Toast
import com.fiveup.dominocounter.R
import com.fiveup.dominocounter.help.Base64Custom
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

import kotlinx.android.synthetic.main.activity_new_championship.*
import kotlinx.android.synthetic.main.content_new_championship.*

class NewChampionshipActivity : AppCompatActivity() {

    val TAG = "NewChampionshipActivity"
    val PREFS_FILENAME = "com.fiveup.dominocounter.prefs"
    var prefs: SharedPreferences? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_new_championship)
        setSupportActionBar(toolbar)

        prefs = this.getSharedPreferences(PREFS_FILENAME, Context.MODE_PRIVATE)

        val ed_text = et_championship_name.text

        fab.setOnClickListener { view ->
            if (ed_text.isEmpty()) {
                Snackbar.make(view, "Insert a title for your new championship", Snackbar.LENGTH_LONG)
                        .setAction("Action", null).show()
            } else {
                // create new registry in championship node
                // with the user in championship/usuarios node

                val name = FirebaseAuth.getInstance().currentUser!!.displayName
                val email = FirebaseAuth.getInstance().currentUser!!.email
                val uid = Base64Custom.codificarBase64(email)

                Log.d(TAG,name+" "+email+" "+uid)

                // championship
                val ref = FirebaseDatabase.getInstance().getReference("championship")
                val keyChampionship = ref.push().key

                val inicio = System.currentTimeMillis()

                data class Championship(
                        val nome: String,
                        val inicio: Long,
                        val owner: String
                )

                // usuario
                data class Usuario(
                        val nome: String,
                        val email: String
                )

                val reff = FirebaseDatabase.getInstance().getReference("usuarios")

                ref.child("$keyChampionship").child("config").setValue(Championship(ed_text.toString(),inicio,uid))
                        .addOnSuccessListener {
                            ref.child("$keyChampionship").child("usuarios").child(uid).setValue(Usuario(name!!,email!!))
                                    .addOnSuccessListener {
                                        reff.child(uid).child("championship").child("$keyChampionship").setValue(true)
                                                .addOnSuccessListener {
                                                    //  sharedPreferences
                                                    val editor = prefs!!.edit()
                                                    editor.putString("keyChampionship", keyChampionship)
                                                    editor.putString("nameChampionship", "${ed_text}")
                                                    editor.commit()
                                                    Toast.makeText(this,"Championship '$ed_text' created :D",Toast.LENGTH_LONG).show()
                                                    val intent = Intent(this@NewChampionshipActivity, InviteActivity::class.java)
                                                    startActivity(intent)
                                                }
                                    }
                        }

                // associate this championship to the user entry as admmin
            }
        }
    }
}