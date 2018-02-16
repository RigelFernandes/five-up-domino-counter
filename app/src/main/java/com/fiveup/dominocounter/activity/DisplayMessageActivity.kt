package com.fiveup.dominocounter.activity

import android.os.Bundle
import android.support.v7.app.AlertDialog
import android.support.v7.app.AppCompatActivity
import android.util.DisplayMetrics
import android.util.Log
import android.view.Menu
import android.view.MenuItem
import android.widget.LinearLayout
import android.widget.Toast
import com.fiveup.dominocounter.R
import com.fiveup.dominocounter.config.ConfiguracaoFirebase
import com.fiveup.dominocounter.help.Preferencias
import com.fiveup.dominocounter.model.Tab2
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import kotlinx.android.synthetic.main.activity_display_message.*
import java.text.SimpleDateFormat
import java.util.*
import java.util.concurrent.TimeUnit






class DisplayMessageActivity : AppCompatActivity() {
    private var identificadorUsuarioLogado: String? = null
    private var usuarioAutenticacao: FirebaseAuth? = null
    var actionVisible: MenuItem? = null
    private var partida = Tab2()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_display_message)

        //       and use variable actionBar instead
        getSupportActionBar()!!.setDisplayHomeAsUpEnabled(true);
        getSupportActionBar()!!.setHomeButtonEnabled(true);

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

        val rootRef = database.reference.child("partidas")
                .child("$key")
        rootRef.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                partida = snapshot.getValue(Tab2::class.java)!!
                Log.d("Valor do tsinicial", partida.tsinicial.toString())
            }

            override fun onCancelled(databaseError: DatabaseError) {

            }
        })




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

            val database = FirebaseDatabase.getInstance()
            val myRef = database.getReference("partidas")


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

        //Timestamp format must be yyyy-MM-dd HH:mm:ss.fffffffff; was '1512760172116'
        when (item.itemId) {
            android.R.id.home->{
                Log.d("Botao sair", "pressionado")
                onBackPressed();

                return true
            }

            R.id.item_finalizar -> {

                val intent = getIntent()
                val key = intent.getStringExtra(MainActivity().EXTRA_MESSAGE)
                val database = FirebaseDatabase.getInstance()
                val myRef = database.getReference("partidas")
                myRef.child("$key").child("status").setValue("Finalizada")
                myRef.child("$key").child("tsfinal").setValue(-1*System.currentTimeMillis())
                val yourmilliseconds = System.currentTimeMillis()
                val sdf = SimpleDateFormat("yyyy-MM-dd HH:mm:ss")
                val tsfinal = Date(yourmilliseconds)
                System.out.println(sdf.format(tsfinal))




                Log.d("Valor do tsinicial fora", partida.tsinicial.toString())
                val yourmillisecondsInicial = partida.tsinicial.toLong() * - 1
                val tsinicial = Date(yourmillisecondsInicial)
                System.out.println(sdf.format(tsinicial))

                val diffInMillisec = tsfinal.getTime() -tsinicial.getTime();
                var diffInSec = TimeUnit.MILLISECONDS.toSeconds(diffInMillisec);
                Log.d("Segundos", diffInSec.toString())
                val seconds = diffInSec % 60;
                Log.d("Segundos2", seconds.toString())
                diffInSec /= 60;
                val minutes =diffInSec % 60;
                Log.d("minutos", minutes.toString())
                diffInSec /= 60;
                val hours = diffInSec % 24;

                //val myRefRanking = database.getReference("ranking").child(identificadorUsuarioLogado)

                val alertDialogTotalvento = AlertDialog.Builder(this@DisplayMessageActivity)
                val layout = LinearLayout(this)

                var resumo = "A partida teve "+hours+" horas, "+minutes+" minutos e "+seconds+" segundos"

                layout.orientation = LinearLayout.VERTICAL

                alertDialogTotalvento.setTitle("Resumo da Partida")
                alertDialogTotalvento.setMessage(resumo)
                alertDialogTotalvento.setCancelable(false)

                alertDialogTotalvento.setNegativeButton("OK") { dialogInterface, i ->
                        finish()
                }

                alertDialogTotalvento.setView(layout)
                alertDialogTotalvento.create()
                alertDialogTotalvento.show()
                //val ts = Timestamp.valueOf((System.currentTimeMillis()).toString())
                //Log.d("teste agora", ts.toString())
                return true
            }

            else -> return super.onOptionsItemSelected(item)
        }
    }


    override fun onBackPressed() {
        super.onBackPressed()
        Log.d("MainActivity", "onBackPressed")
        Toast.makeText(this, "onBackPressed", Toast.LENGTH_SHORT).show()
        val intent = getIntent()
        val key = intent.getStringExtra(MainActivity().EXTRA_MESSAGE)
        val database = FirebaseDatabase.getInstance()
        val myRef = database.getReference("partidas")
        myRef.child("$key").removeValue()
    }
}
