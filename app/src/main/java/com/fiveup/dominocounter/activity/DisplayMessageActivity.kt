package com.fiveup.dominocounter.activity

import android.os.Bundle
import android.support.v7.app.AppCompatActivity
import android.util.DisplayMetrics
import android.util.Log
import android.view.Menu
import android.view.MenuItem
import com.fiveup.dominocounter.R
import com.fiveup.dominocounter.config.ConfiguracaoFirebase
import com.fiveup.dominocounter.help.Preferencias
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import kotlinx.android.synthetic.main.activity_display_message.*



class DisplayMessageActivity : AppCompatActivity() {
    private var identificadorUsuarioLogado: String? = null
    private var usuarioAutenticacao: FirebaseAuth? = null
    var actionVisible: MenuItem? = null


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_display_message)

        // Get the Intent that started this activity and extract the string
        val intent = getIntent()
        val key = intent.getStringExtra(MainActivity().EXTRA_MESSAGE)

        val displaymetrics = DisplayMetrics()
        windowManager.defaultDisplay.getMetrics(displaymetrics)
        val width = displaymetrics.widthPixels
        val buttonWidth = width / 2

        Log.d("Teste display", ""+width )
        Log.d("Teste display",""+buttonWidth )

        plusTeamThem.setPadding(buttonWidth-150,minusTeamThem.paddingTop, minusTeamThem.paddingRight, minusTeamThem.paddingBottom)
        minusTeamThem.setPadding(buttonWidth-150,minusTeamThem.paddingTop, minusTeamThem.paddingRight, minusTeamThem.paddingBottom)
        plusTeamUs.setPadding(buttonWidth-150,minusTeamThem.paddingTop, minusTeamThem.paddingRight, minusTeamThem.paddingBottom)
        minusTeamUs.setPadding(buttonWidth-150,minusTeamThem.paddingTop, minusTeamThem.paddingRight, minusTeamThem.paddingBottom)


        val preferencias = Preferencias(this@DisplayMessageActivity)
        identificadorUsuarioLogado = preferencias.getIdentificador()

        usuarioAutenticacao = ConfiguracaoFirebase.getFirebaseAutenticacao()

        val database = FirebaseDatabase.getInstance()
        val myRef1 = database.getReference("partidas").child("$key").child("placar1")
        myRef1.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(dataSnapshot: DataSnapshot) {
                // This method is called once with the initial value and again
                // whenever data at this location is updated.
                val value = dataSnapshot.getValue(Long::class.java)
                counterThem.text = "$value"
                if (value != null) {
                    value.toInt()
                    if (value.toInt() >= 40) {
                        actionVisible?.setVisible(true)
                        actionVisible?.setTitleCondensed("Finalizar Partida")
                    }
                }
            }

            override fun onCancelled(error: DatabaseError) {
                // Failed to read value
                //Log.w(TAG, "Failed to read value.", error.toException())
            }
        })

        val myRef2 = database.getReference("partidas").child("$key").child("placar2")
        myRef2.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(dataSnapshot: DataSnapshot) {
                // This method is called once with the initial value and again
                // whenever data at this location is updated.
                val value = dataSnapshot.getValue(Long::class.java)
                counterUs.text = "$value"
                if (value != null) {
                    value.toInt()
                    if (value.toInt() >= 40) {
                        actionVisible?.setVisible(true)
                        actionVisible?.setTitleCondensed("Finalizar Partida")
                    }
                }
            }

            override fun onCancelled(error: DatabaseError) {
                // Failed to read value
                //Log.w(TAG, "Failed to read value.", error.toException())
            }
        })

        var a = 0
        var b = 0

        plusTeamThem.setOnClickListener({
            b = b + 1
            //Toast.makeText(this,"$b", Toast.LENGTH_LONG).show()
            //val tsLong = System.currentTimeMillis() / 1000
            //val ts = tsLong.toString()

            var user = usuarioAutenticacao!!.currentUser;
            val database = FirebaseDatabase.getInstance()
            val myRef = database.getReference("partidas")
            val myRefRanking = database.getReference("ranking").child(identificadorUsuarioLogado)

            /*myRefRanking.addListenerForSingleValueEvent(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    if (snapshot.hasChild("pontos")) {
                        Log.d("testelouco", "deu certo")
                    } else {
                        carregarChecklist()
                    }
                }

                override fun onCancelled(databaseError: DatabaseError) {

                }
            })


            .child("nome").setValue(user?.displayName)*/

            myRefRanking.child(identificadorUsuarioLogado).child("pontos").setValue(b)
            myRef.child("$key").child("placar1").setValue(b)
        })

        minusTeamThem.setOnClickListener({
            b = b -1
            //Toast.makeText(this,"$b", Toast.LENGTH_LONG).show()
            //val tsLong = System.currentTimeMillis() / 1000
            //val ts = tsLong.toString()
            var user = usuarioAutenticacao!!.currentUser;
            val database = FirebaseDatabase.getInstance()
            val myRef = database.getReference("partidas")
            val myRefRanking = database.getReference("ranking")
            myRefRanking.child(identificadorUsuarioLogado).child("nome").setValue(user?.displayName)
            myRefRanking.child(identificadorUsuarioLogado).child("pontos").setValue(b)



            myRef.child("$key").child("placar1").setValue(b)
        })

        plusTeamUs.setOnClickListener({
            a = a +1
            //Toast.makeText(this,"$a", Toast.LENGTH_LONG).show()

            val tsLong = System.currentTimeMillis() / 1000
            val ts = tsLong.toString()

            val database = FirebaseDatabase.getInstance()
            val myRef = database.getReference("partidas")

            myRef.child("$key").child("placar2").setValue(a)
        })

        minusTeamUs.setOnClickListener({
            a = a - 1
            //Toast.makeText(this,"enviou os dados", Toast.LENGTH_LONG).show()

            val tsLong = System.currentTimeMillis() / 1000
            val ts = tsLong.toString()

            val database = FirebaseDatabase.getInstance()
            val myRef = database.getReference("partidas")

            myRef.child("$key").child("placar2").setValue(a)
        })

    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        // Inflate the menu; this adds items to the action bar if it is present.
        menuInflater.inflate(R.menu.menu_contador, menu)

        actionVisible = menu.findItem(R.id.item_finalizar)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.
        when (item.itemId) {
            R.id.item_finalizar -> {
                val intent = getIntent()
                val key = intent.getStringExtra(MainActivity().EXTRA_MESSAGE)
                val database = FirebaseDatabase.getInstance()
                val myRef = database.getReference("partidas")
                myRef.child("$key").child("status").setValue("Finalizada")


                return true
            }

            else -> return super.onOptionsItemSelected(item)
        }
    }

    override fun onBackPressed() {
        // Do Here what ever you want do on back press;
        // Previne que o contador se feche ao clicar
    }
}
