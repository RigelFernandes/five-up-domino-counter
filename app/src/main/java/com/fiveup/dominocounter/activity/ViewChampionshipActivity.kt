package com.fiveup.dominocounter.activity

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import android.support.design.widget.Snackbar
import android.widget.TextView
import android.widget.Toast
import com.fiveup.dominocounter.R
import com.fiveup.dominocounter.config.ConfiguracaoFirebase
import com.fiveup.dominocounter.help.Base64Custom
import com.google.firebase.database.FirebaseDatabase
import kotlinx.android.synthetic.main.activity_view_championship.*

class ViewChampionshipActivity : AppCompatActivity() {

    val PREFS_FILENAME = "com.fiveup.dominocounter.prefs"
    var prefs: SharedPreferences? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_view_championship)

        prefs = this.getSharedPreferences(PREFS_FILENAME, Context.MODE_PRIVATE)

        val nameChampionship = prefs!!.getString("nameChampionship","DEFAULT")

        val keyChampionship = prefs!!.getString("keyChampionship","DEFAULT")
//        val mActionBarToolbar = findViewById<android.support.v7.widget.Toolbar>(R.id.toolbar)
//        setSupportActionBar(mActionBarToolbar)
//        supportActionBar?.setTitle("View $nameChampionship")

        val tv_championship_name = findViewById<TextView>(R.id.ed_championship_name)

        tv_championship_name.setText("$nameChampionship")

        Snackbar.make(tv_championship_name, "Check $nameChampionship championship settings!", Snackbar.LENGTH_LONG)
                .setAction("Action", null).show()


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
                                            val intent = Intent(this@ViewChampionshipActivity,MainActivity::class.java)
                                            startActivity(intent)
                                        }
                            }

                }
    }
}
