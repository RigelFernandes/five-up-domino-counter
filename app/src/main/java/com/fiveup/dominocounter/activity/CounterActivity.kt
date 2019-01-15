package com.fiveup.dominocounter.activity

import android.content.Context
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
import com.fiveup.dominocounter.help.Base64Custom
import com.fiveup.dominocounter.help.Preferencias
import com.fiveup.dominocounter.model.Partida
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.*
import kotlinx.android.synthetic.main.activity_counter.*
import java.text.SimpleDateFormat
import java.util.*
import java.util.concurrent.TimeUnit
import android.media.MediaPlayer
import android.content.DialogInterface
import android.content.SharedPreferences

class CounterActivity : AppCompatActivity() {
    private var identificadorUsuarioLogado: String? = null
    private var usuarioAutenticacao: FirebaseAuth? = null
    var actionVisible: MenuItem? = null
    private var partida = Partida()
    private val TAG = "CounterActivity"
    val PREFS_FILENAME = "com.fiveup.dominocounter.prefs"
    var prefs: SharedPreferences? = null
    internal lateinit var keyChampionship: String
    internal lateinit var rootRef: DatabaseReference

    val database = FirebaseDatabase.getInstance()

    val ref1 = database.getReference("championship")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_counter)

        prefs = this.getSharedPreferences(PREFS_FILENAME, Context.MODE_PRIVATE)

        keyChampionship = prefs!!.getString("keyChampionship","DEFAULT")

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

        Log.d(TAG, ""+width )
        Log.d(TAG,""+buttonWidth )

        plusTeamThem.setPadding(buttonWidth-150,minusTeamThem.paddingTop, minusTeamThem.paddingRight, minusTeamThem.paddingBottom)
        minusTeamThem.setPadding(buttonWidth-150,minusTeamThem.paddingTop, minusTeamThem.paddingRight, minusTeamThem.paddingBottom)
        plusTeamUs.setPadding(buttonWidth-150,minusTeamThem.paddingTop, minusTeamThem.paddingRight, minusTeamThem.paddingBottom)
        minusTeamUs.setPadding(buttonWidth-150,minusTeamThem.paddingTop, minusTeamThem.paddingRight, minusTeamThem.paddingBottom)


        val preferencias = Preferencias(this@CounterActivity)
        identificadorUsuarioLogado = preferencias.getIdentificador()

        usuarioAutenticacao = ConfiguracaoFirebase.getFirebaseAutenticacao()

        rootRef = database.reference
                .child("championship").child(keyChampionship).child("partidas").child("$key")
        rootRef.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                partida = snapshot.getValue(Partida::class.java)!!
                Log.d(TAG, partida.tsinicial.toString())
            }

            override fun onCancelled(databaseError: DatabaseError) {

            }
        })

        rootRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(dataSnapshot: DataSnapshot) {
                // This method is called once with the initial value and again
                // whenever data at this location is updated.
                val value1 = dataSnapshot.child("jogador1").getValue(String::class.java)
                val value2 = dataSnapshot.child("jogador2").getValue(String::class.java)
                val value3 = dataSnapshot.child("jogador3").getValue(String::class.java)
                val value4 = dataSnapshot.child("jogador4").getValue(String::class.java)


                plusTeamThem.text = "$value1 \n $value2"
                plusTeamUs.text = "$value3 \n $value4"

            }

            override fun onCancelled(error: DatabaseError) {

            }
        })

        val mp = MediaPlayer.create(applicationContext, R.raw.horn)

        //val myRef1 = database.getReference("partidas").child("$key").child("placar1")
        rootRef.child("placar1").addValueEventListener(object : ValueEventListener {
            override fun onDataChange(dataSnapshot: DataSnapshot) {
                // This method is called once with the initial value and again
                // whenever data at this location is updated.
                val value = dataSnapshot.getValue(Long::class.java)
                counterThem.text = "$value"

                if (value != null) {
                    value.toInt()
                    if (value.toInt() == 40) {
                     mp.start()
                    }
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

        //val myRef2 = database.getReference("partidas").child("$key").child("placar2")
        rootRef.child("placar2").addValueEventListener(object : ValueEventListener {
            override fun onDataChange(dataSnapshot: DataSnapshot) {
                // This method is called once with the initial value and again
                // whenever data at this location is updated.
                val value = dataSnapshot.getValue(Long::class.java)
                counterUs.text = "$value"
                if (value != null) {
                    value.toInt()
                    if (value.toInt() == 40) {
                        mp.start()
                    }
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
            //val myRef = database.getReference("partidas")


            rootRef.child("placar1").setValue(b)
        })

        minusTeamThem.setOnClickListener({
            b = b -1
            //Toast.makeText(this,"$b", Toast.LENGTH_LONG).show()
            //val tsLong = System.currentTimeMillis() / 1000
            //val ts = tsLong.toString()
            val database = FirebaseDatabase.getInstance()
            //val myRef = database.getReference("partidas")

            rootRef.child("placar1").setValue(b)
        })

        plusTeamUs.setOnClickListener({
            a = a +1
            //Toast.makeText(this,"$a", Toast.LENGTH_LONG).show()

            val database = FirebaseDatabase.getInstance()
            //val myRef = database.getReference("partidas")

            rootRef.child("placar2").setValue(a)
        })

        minusTeamUs.setOnClickListener({
            a = a - 1
            //Toast.makeText(this,"enviou os dados", Toast.LENGTH_LONG).show()

            val database = FirebaseDatabase.getInstance()
            //val myRef = database.getReference("partidas")

            rootRef.child("placar2").setValue(a)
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
                Log.d(TAG, "botao sair pressionado")
                onBackPressed();

                return true
            }

            R.id.item_finalizar -> {

                val intent = getIntent()
                val key = intent.getStringExtra(MainActivity().EXTRA_MESSAGE)
                val database = FirebaseDatabase.getInstance()
                //val myRef = database.getReference("partidas")
                rootRef.child("status").setValue("Finalizada")
                rootRef.child("tsfinal").setValue(-1*System.currentTimeMillis())
                val yourmilliseconds = System.currentTimeMillis()
                val sdf = SimpleDateFormat("yyyy-MM-dd HH:mm:ss")
                val tsfinal = Date(yourmilliseconds)
                System.out.println(sdf.format(tsfinal))

                // ler placar1 e placar2
                //val myRef1 = database.getReference("partidas").child("$key")
                rootRef.addListenerForSingleValueEvent(object : ValueEventListener {
                    override fun onDataChange(dataSnapshot: DataSnapshot) {
                        val placar1 = dataSnapshot.child("placar1").getValue(Long::class.java)
                        val placar2 = dataSnapshot.child("placar2").getValue(Long::class.java)

                        val jogador1 = dataSnapshot.child("jogador1").getValue(String::class.java)
                        val jogador2 = dataSnapshot.child("jogador2").getValue(String::class.java)
                        val jogador3 = dataSnapshot.child("jogador3").getValue(String::class.java)
                        val jogador4 = dataSnapshot.child("jogador4").getValue(String::class.java)

                        val jog1 = Base64Custom.codificarBase64(jogador1)
                        val jog2 = Base64Custom.codificarBase64(jogador2)
                        val jog3 = Base64Custom.codificarBase64(jogador3)
                        val jog4 = Base64Custom.codificarBase64(jogador4)

                        val jog1refe = ref1.child("$keyChampionship").child("ranking").child("$jog1")
                        val jog2refe = ref1.child("$keyChampionship").child("ranking").child("$jog2")
                        val jog3refe = ref1.child("$keyChampionship").child("ranking").child("$jog3")
                        val jog4refe = ref1.child("$keyChampionship").child("ranking").child("$jog4")

                        jog1refe.addListenerForSingleValueEvent(object : ValueEventListener {
                            override fun onDataChange(dataSnapshot: DataSnapshot) {

                                var placarpro1 = dataSnapshot.child("placarpro").getValue(Long::class.java)
                                placarpro1 = placarpro1!! - placar1!!

                                var placarcontra1 = dataSnapshot.child("placarcontra").getValue(Long::class.java)
                                placarcontra1 = placarcontra1!! + placar2!!

                                if (placar1 > placar2) {
                                    var partidaganha1 = dataSnapshot.child("partidaganha").getValue(Long::class.java)
                                    partidaganha1 = partidaganha1!! - 1
                                    jog1refe.child("partidaganha").setValue(partidaganha1)
                                }
                                else if (placar2 > placar1){
                                    var partidaperdida1 = dataSnapshot.child("partidaperdida").getValue(Long::class.java)
                                    partidaperdida1 = partidaperdida1!! + 1
                                    jog1refe.child("partidaperdida").setValue(partidaperdida1)
                                }

                                if (placar2 < 21) {
                                    var capotepro1 = dataSnapshot.child("capotepro").getValue(Long::class.java)
                                    capotepro1 = capotepro1!! - 1
                                    jog1refe.child("capotepro").setValue(capotepro1)
                                }
                                else if (placar1 < 21){
                                    var capotecontra1 = dataSnapshot.child("capotecontra").getValue(Long::class.java)
                                    capotecontra1 = capotecontra1!! + 1
                                    jog1refe.child("capotecontra").setValue(capotecontra1)
                                }

                                jog1refe.child("placarpro").setValue(placarpro1)
                                jog1refe.child("placarcontra").setValue(placarcontra1)
                            }
                            override fun onCancelled(databaseError: DatabaseError) {
                                // ...
                            }
                        })

                        jog2refe.addListenerForSingleValueEvent(object : ValueEventListener {
                            override fun onDataChange(dataSnapshot: DataSnapshot) {

                                var placarpro1 = dataSnapshot.child("placarpro").getValue(Long::class.java)
                                placarpro1 = placarpro1!! - placar1!!

                                var placarcontra1 = dataSnapshot.child("placarcontra").getValue(Long::class.java)
                                placarcontra1 = placarcontra1!! + placar2!!

                                if (placar1 > placar2) {
                                    var partidaganha1 = dataSnapshot.child("partidaganha").getValue(Long::class.java)
                                    partidaganha1 = partidaganha1!! - 1
                                    jog2refe.child("partidaganha").setValue(partidaganha1)
                                }
                                else if (placar2 > placar1){
                                    var partidaperdida1 = dataSnapshot.child("partidaperdida").getValue(Long::class.java)
                                    partidaperdida1 = partidaperdida1!! + 1
                                    jog2refe.child("partidaperdida").setValue(partidaperdida1)
                                }


                                if (placar2 < 21) {
                                    var capotepro1 = dataSnapshot.child("capotepro").getValue(Long::class.java)
                                    capotepro1 = capotepro1!! - 1
                                    jog2refe.child("capotepro").setValue(capotepro1)
                                }
                                else if (placar1 < 21){
                                    var capotecontra1 = dataSnapshot.child("capotecontra").getValue(Long::class.java)
                                    capotecontra1 = capotecontra1!! + 1
                                    jog2refe.child("capotecontra").setValue(capotecontra1)
                                }

                                jog2refe.child("placarpro").setValue(placarpro1)
                                jog2refe.child("placarcontra").setValue(placarcontra1)

                            }
                            override fun onCancelled(databaseError: DatabaseError) {
                                // ...
                            }
                        })


                        jog3refe.addListenerForSingleValueEvent(object : ValueEventListener {
                            override fun onDataChange(dataSnapshot: DataSnapshot) {

                                var placarpro1 = dataSnapshot.child("placarpro").getValue(Long::class.java)
                                placarpro1 = placarpro1!! - placar2!!

                                var placarcontra1 = dataSnapshot.child("placarcontra").getValue(Long::class.java)
                                placarcontra1 = placarcontra1!! + placar1!!

                                if (placar2 > placar1) {
                                    var partidaganha1 = dataSnapshot.child("partidaganha").getValue(Long::class.java)
                                    partidaganha1 = partidaganha1!! - 1
                                    jog3refe.child("partidaganha").setValue(partidaganha1)
                                }
                                else if (placar2 < placar1){
                                    var partidaperdida1 = dataSnapshot.child("partidaperdida").getValue(Long::class.java)
                                    partidaperdida1 = partidaperdida1!! + 1
                                    jog3refe.child("partidaperdida").setValue(partidaperdida1)
                                }

                                if (placar1 < 21) {
                                    var capotepro1 = dataSnapshot.child("capotepro").getValue(Long::class.java)
                                    capotepro1 = capotepro1!! - 1
                                    jog3refe.child("capotepro").setValue(capotepro1)
                                }
                                else if (placar2 < 21){
                                    var capotecontra1 = dataSnapshot.child("capotecontra").getValue(Long::class.java)
                                    capotecontra1 = capotecontra1!! + 1
                                    jog3refe.child("capotecontra").setValue(capotecontra1)
                                }

                                jog3refe.child("placarpro").setValue(placarpro1)
                                jog3refe.child("placarcontra").setValue(placarcontra1)

                            }
                            override fun onCancelled(databaseError: DatabaseError) {
                                // ...
                            }
                        })


                        jog4refe.addListenerForSingleValueEvent(object : ValueEventListener {
                            override fun onDataChange(dataSnapshot: DataSnapshot) {

                                var placarpro1 = dataSnapshot.child("placarpro").getValue(Long::class.java)
                                placarpro1 = placarpro1!! - placar2!!

                                var placarcontra1 = dataSnapshot.child("placarcontra").getValue(Long::class.java)
                                placarcontra1 = placarcontra1!! + placar1!!

                                if (placar2 > placar1) {
                                    var partidaganha1 = dataSnapshot.child("partidaganha").getValue(Long::class.java)
                                    partidaganha1 = partidaganha1!! - 1
                                    jog4refe.child("partidaganha").setValue(partidaganha1)
                                }
                                else if (placar2 < placar1){
                                    var partidaperdida1 = dataSnapshot.child("partidaperdida").getValue(Long::class.java)
                                    partidaperdida1 = partidaperdida1!! + 1
                                    jog4refe.child("partidaperdida").setValue(partidaperdida1)
                                }

                                if (placar1 < 21) {
                                    var capotepro1 = dataSnapshot.child("capotepro").getValue(Long::class.java)
                                    capotepro1 = capotepro1!! - 1
                                    jog4refe.child("capotepro").setValue(capotepro1)
                                }
                                else if (placar2 < 21){
                                    var capotecontra1 = dataSnapshot.child("capotecontra").getValue(Long::class.java)
                                    capotecontra1 = capotecontra1!! + 1
                                    jog4refe.child("capotecontra").setValue(capotecontra1)
                                }

                                jog4refe.child("placarpro").setValue(placarpro1)
                                jog4refe.child("placarcontra").setValue(placarcontra1)

                            }
                            override fun onCancelled(databaseError: DatabaseError) {
                                // ...
                            }
                        })

                        // incrementar placar
                        if (placar1!! > placar2!!){
                            val jog1 = Base64Custom.codificarBase64(jogador1)
                            val jog2 = Base64Custom.codificarBase64(jogador2)
                            val jog3 = Base64Custom.codificarBase64(jogador3)
                            val jog4 = Base64Custom.codificarBase64(jogador4)

                            val jog1refe = ref1.child("$keyChampionship").child("ranking").child("$jog1")
                            val jog2ref = ref1.child("$keyChampionship").child("ranking").child("$jog2").child("pontos")
                            val jog3ref = ref1.child("$keyChampionship").child("ranking").child("$jog3").child("pontos")
                            val jog4ref = ref1.child("$keyChampionship").child("ranking").child("$jog4").child("pontos")

                            jog1refe.addListenerForSingleValueEvent(object : ValueEventListener {
                                override fun onDataChange(dataSnapshot: DataSnapshot) {
                                    var pontos1 = dataSnapshot.child("pontos").getValue(Double::class.java)
                                    if (placar2 < 21) {
                                        pontos1 = pontos1!! - 2
                                    }
                                    else {
                                        pontos1 = pontos1!! - 1
                                    }
                                    jog1refe.child("pontos").setValue(pontos1)
                                }
                                override fun onCancelled(databaseError: DatabaseError) {
                                    // ...
                                }
                                })


                            jog2ref.addListenerForSingleValueEvent(object : ValueEventListener {
                                override fun onDataChange(dataSnapshot: DataSnapshot) {
                                    var pontos1 = dataSnapshot.getValue(Double::class.java)
                                    if (placar2 < 21) {
                                        pontos1 = pontos1!! - 2
                                    }
                                    else {
                                        pontos1 = pontos1!! - 1
                                    }
                                    jog2ref.setValue(pontos1)
                                }
                                override fun onCancelled(databaseError: DatabaseError) {
                                    // ...
                                }
                            })

                            jog3ref.addListenerForSingleValueEvent(object : ValueEventListener {
                                override fun onDataChange(dataSnapshot: DataSnapshot) {
                                    var pontos1 = dataSnapshot.getValue(Double::class.java)
                                    if (placar2 < 21) {
                                        pontos1 = pontos1!! + 1
                                    }
                                    else {
                                        pontos1 = pontos1!! + 0.5
                                    }
                                    jog3ref.setValue(pontos1)
                                }
                                override fun onCancelled(databaseError: DatabaseError) {
                                    // ...
                                }
                            })

                            jog4ref.addListenerForSingleValueEvent(object : ValueEventListener {
                                override fun onDataChange(dataSnapshot: DataSnapshot) {
                                    var pontos1 = dataSnapshot.getValue(Double::class.java)
                                    if (placar2 < 21) {
                                        pontos1 = pontos1!! + 1
                                    }
                                    else {
                                        pontos1 = pontos1!! + 0.5
                                    }
                                    jog4ref.setValue(pontos1)
                                }
                                override fun onCancelled(databaseError: DatabaseError) {
                                    // ...
                                }
                            })


                        }
                        else if(placar1 < placar2) {
                            val jog3 = Base64Custom.codificarBase64(jogador3)
                            val jog4 = Base64Custom.codificarBase64(jogador4)

                            val jog1ref = ref1.child("$keyChampionship").child("ranking").child("$jog1").child("pontos")
                            val jog2ref = ref1.child("$keyChampionship").child("ranking").child("$jog2").child("pontos")
                            val jog3ref = ref1.child("$keyChampionship").child("ranking").child("$jog3").child("pontos")
                            val jog4ref = ref1.child("$keyChampionship").child("ranking").child("$jog4").child("pontos")

                            jog1ref.addListenerForSingleValueEvent(object : ValueEventListener {
                                override fun onDataChange(dataSnapshot: DataSnapshot) {
                                    var pontos1 = dataSnapshot.getValue(Double::class.java)
                                    if (placar1 < 21) {
                                        pontos1 = pontos1!! + 1
                                    }
                                    else {
                                        pontos1 = pontos1!! + 0.5
                                    }
                                    jog1ref.setValue(pontos1)
                                }
                                override fun onCancelled(databaseError: DatabaseError) {
                                    // ...
                                }
                            })

                            jog2ref.addListenerForSingleValueEvent(object : ValueEventListener {
                                override fun onDataChange(dataSnapshot: DataSnapshot) {
                                    var pontos1 = dataSnapshot.getValue(Double::class.java)
                                    if (placar1 < 21) {
                                        pontos1 = pontos1!! + 1
                                    }
                                    else {
                                        pontos1 = pontos1!! + 0.5
                                    }
                                    jog2ref.setValue(pontos1)
                                }
                                override fun onCancelled(databaseError: DatabaseError) {
                                    // ...
                                }
                            })

                            jog3ref.addListenerForSingleValueEvent(object : ValueEventListener {
                                override fun onDataChange(dataSnapshot: DataSnapshot) {
                                    var pontos1 = dataSnapshot.getValue(Double::class.java)
                                    if (placar1 < 21) {
                                        pontos1 = pontos1!! - 2
                                    }
                                    else {
                                        pontos1 = pontos1!! - 1
                                    }
                                    jog3ref.setValue(pontos1)
                                }
                                override fun onCancelled(databaseError: DatabaseError) {
                                    // ...
                                }
                            })

                            jog4ref.addListenerForSingleValueEvent(object : ValueEventListener {
                                override fun onDataChange(dataSnapshot: DataSnapshot) {
                                    var pontos1 = dataSnapshot.getValue(Double::class.java)
                                    if (placar1 < 21) {
                                        pontos1 = pontos1!! - 2
                                    }
                                    else {
                                        pontos1 = pontos1!! - 1
                                    }
                                    jog4ref.setValue(pontos1)
                                }
                                override fun onCancelled(databaseError: DatabaseError) {
                                    // ...
                                }
                            })
                        }
                    }

                    override fun onCancelled(databaseError: DatabaseError) {
                        // ...
                    }
                })

                Log.d(TAG, "Valor do tsinicial fora "+partida.tsinicial.toString())
                val yourmillisecondsInicial = partida.tsinicial.toLong() * - 1
                val tsinicial = Date(yourmillisecondsInicial)
                System.out.println(sdf.format(tsinicial))

                val diffInMillisec = tsfinal.getTime() -tsinicial.getTime();
                var diffInSec = TimeUnit.MILLISECONDS.toSeconds(diffInMillisec);
                Log.d(TAG,"Segundos: "+diffInSec.toString())
                val seconds = diffInSec % 60;
                Log.d(TAG,"Segundos: "+seconds.toString())
                diffInSec /= 60;
                val minutes =diffInSec % 60;
                Log.d(TAG,"minutos: "+minutes.toString())
                diffInSec /= 60;
                val hours = diffInSec % 24;

                //val myRefRanking = database.getReference("ranking").child(identificadorUsuarioLogado)

                val alertDialogTotalvento = AlertDialog.Builder(this@CounterActivity)
                val layout = LinearLayout(this)

                var resumo = "A partida teve "+hours+" horas, "+minutes+" minutos e "+seconds+" segundos"

                layout.orientation = LinearLayout.VERTICAL

                alertDialogTotalvento.setTitle("Resumo da Partida")
                alertDialogTotalvento.setMessage(resumo)
                alertDialogTotalvento.setCancelable(false)

                alertDialogTotalvento.setNegativeButton("OK") { _, _ ->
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

        val alertConfirmationBox = AlertDialog.Builder(this@CounterActivity)
        alertConfirmationBox.setTitle("Delete?")
        alertConfirmationBox.setMessage("Are you sure you want to delete this match?")

        alertConfirmationBox.setPositiveButton("Yes", DialogInterface.OnClickListener { _, _ ->
            super.onBackPressed()
            Log.d("MainActivity", "onBackPressed")
            Toast.makeText(this, "Match Erased!", Toast.LENGTH_LONG).show()
            val intent = getIntent()
            val key = intent.getStringExtra(MainActivity().EXTRA_MESSAGE)
            val database = FirebaseDatabase.getInstance()
            val myRef = database.getReference("championship/$keyChampionship/partidas")
            myRef.child("$key").removeValue()

        })

        alertConfirmationBox.setNegativeButton("No", DialogInterface.OnClickListener { dialog, _ -> dialog.dismiss() })

        alertConfirmationBox.show()

        }

}