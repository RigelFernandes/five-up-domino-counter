package com.fiveup.dominocounter.activity

import android.content.Intent
import android.os.Bundle
import android.os.SystemClock
import android.support.v7.app.AppCompatActivity
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.ListView
import com.fiveup.dominocounter.R
import com.fiveup.dominocounter.config.ConfiguracaoFirebase
import com.fiveup.dominocounter.help.AutoResizeTextView
import com.fiveup.dominocounter.help.Base64Custom
import com.fiveup.dominocounter.model.Usuario
import com.google.firebase.database.*
import java.util.*

/**
 * Created by goett on 09/02/18.
 */
class ChamaPartida : AppCompatActivity() {
    private var editPalavra: EditText? = null
    private var listVPesquisa: ListView? = null
    private var text1: AutoResizeTextView? = null
    private var text2: AutoResizeTextView? = null
    private var text3: AutoResizeTextView? = null
    private var text4: AutoResizeTextView? = null

    private var firebaseDatabase: FirebaseDatabase? = null
    private var databaseReference: DatabaseReference? = null

    private val listPessoa = ArrayList<Usuario>()
    private val arrayAdapterPessoa: ArrayAdapter<Usuario>? = null
    private var arrayAdapterString: ArrayAdapter<String>? = null
    private val list = ArrayList<String>()
    private val listParametrosPartida = ArrayList<String>()
    internal lateinit var usuarioSelecionado: String
    //var actionVisible: MenuItem? = null

    //companion object {
    val EXTRA_MESSAGE = "com.fiveup.dominocounter.MESSAGE"
    val EXTRA_JOG1 = "com.fiveup.dominocounter.JOG1"
    val EXTRA_JOG2 = "com.fiveup.dominocounter.JOG2"
    val EXTRA_JOG3 = "com.fiveup.dominocounter.JOG3"
    val EXTRA_JOG4 = "com.fiveup.dominocounter.JOG4"
    //}

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.add_jogadores)

        // Get the Intent that started this activity and extract the string
        /*Intent intent = getIntent();
        String key = intent.getStringExtra(new MainActivity().getEXTRA_MESSAGE());*/
        inicializarComponentes()
        inicializarFirebase()
        eventoEdit()

        text1!!.setOnClickListener { text1!!.text = "" }
        text2!!.setOnClickListener { text2!!.text = "" }
        text3!!.setOnClickListener { text3!!.text = "" }
        text4!!.setOnClickListener { text4!!.text = "" }



        listVPesquisa!!.onItemClickListener = AdapterView.OnItemClickListener { adapterView, view, i, l ->
            usuarioSelecionado = adapterView.getItemAtPosition(i) as String

            if (usuarioSelecionado == text1!!.text ||
                    usuarioSelecionado == text2!!.text ||
                    usuarioSelecionado == text3!!.text ||
                    usuarioSelecionado == text4!!.text)
                return@OnItemClickListener

            if (text1!!.text == "") {
                text1!!.text = usuarioSelecionado
                return@OnItemClickListener
            }
            if (text2!!.text == "") {
                text2!!.text = usuarioSelecionado
                return@OnItemClickListener
            }
            if (text3!!.text == "") {
                text3!!.text = usuarioSelecionado
                return@OnItemClickListener
            }
            if (text4!!.text == "") {
                text4!!.text = usuarioSelecionado
                return@OnItemClickListener
            }

            Log.d("TagNome", usuarioSelecionado)
        }

    }

    private fun eventoEdit() {
        editPalavra!!.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(charSequence: CharSequence, i: Int, i1: Int, i2: Int) {

            }

            override fun onTextChanged(charSequence: CharSequence, i: Int, i1: Int, i2: Int) {

            }


            override fun afterTextChanged(editable: Editable) {
                val palavra = editPalavra!!.text.toString().trim { it <= ' ' }
                pesquisarPalavra(palavra)
            }
        })
    }

    private fun pesquisarPalavra(palavra: String) {
        val query: Query
        if (palavra == "") {
            query = databaseReference!!.child("usuarios").orderByChild("nome")
        } else {
            query = databaseReference!!.child("usuarios").orderByChild("nome").startAt(palavra).endAt(palavra + "uf8ff")
        }
        listPessoa.clear()
        list.clear()

        query.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(dataSnapshot: DataSnapshot) {
                for (objSnapshot in dataSnapshot.children) {
                    val p = objSnapshot.getValue(Usuario::class.java)
                    if (p != null) {
                        listPessoa.add(p)
                    }
                    list.add(p!!.email)
                }

                arrayAdapterString = ArrayAdapter(this@ChamaPartida, android.R.layout.simple_list_item_1, list)
                listVPesquisa!!.adapter = arrayAdapterString
            }

            override fun onCancelled(databaseError: DatabaseError) {

            }
        })


    }

    private fun inicializarFirebase() {
        //FirebaseApp.initializeApp(this@ChamaPartida)
        databaseReference = ConfiguracaoFirebase.getFirebase()
    }

    private fun inicializarComponentes() {
        editPalavra = findViewById<View>(R.id.editPalavra) as EditText
        listVPesquisa = findViewById<View>(R.id.listVPesquisa) as ListView
        text1 = findViewById<View>(R.id.text1) as AutoResizeTextView
        text2 = findViewById<View>(R.id.text2) as AutoResizeTextView
        text3 = findViewById<View>(R.id.text3) as AutoResizeTextView
        text4 = findViewById<View>(R.id.text4) as AutoResizeTextView
    }

    override fun onResume() {
        super.onResume()
        pesquisarPalavra("")
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        // Inflate the menu; this adds items to the action bar if it is present.
        menuInflater.inflate(R.menu.menu_nova_partida, menu)

        //actionVisible = menu.findItem(R.id.item_pronto)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.

        //Timestamp format must be yyyy-MM-dd HH:mm:ss.fffffffff; was '1512760172116'
        when (item.itemId) {

            R.id.item_pronto -> {
                Log.d("Teste","Pressionado")
                if (text1!!.text != "" && text2!!.text != "" && text3!!.text != "" && text4!!.text != "") {
                    val database = FirebaseDatabase.getInstance()

                    val jog1hash = Base64Custom.codificarBase64(text1!!.text as String)
                    val jog2hash = Base64Custom.codificarBase64(text2!!.text as String)
                    val jog3hash = Base64Custom.codificarBase64(text3!!.text as String)
                    val jog4hash = Base64Custom.codificarBase64(text4!!.text as String)

                    //Log.d("medal golden",""+goldMedal1)

                    val myRef = database.getReference("partidas")
                    val key = database.getReference("jobs").push().key

                    data class Partida(
                            val jogador1: String,
                            val jogador2: String,
                            val jogador3: String,
                            val jogador4: String,
                            val placar1: Int,
                            val placar2: Int,
                            val status: String = "Andamento",
                            val tsinicial: Long = -1*System.currentTimeMillis(),
                            val tsinicialelapsed: Long = SystemClock.elapsedRealtime(),
                            val tsfinal: Long = 0)

                    data class Medals(
                            val jog1Gold: Int,
                            val jog1Silver: Int,
                            val jog1Bronze: Int,
                            val jog2Gold: Int,
                            val jog2Silver: Int,
                            val jog2Bronze: Int,
                            val jog3Gold: Int,
                            val jog3Silver: Int,
                            val jog3Bronze: Int,
                            val jog4Gold: Int,
                            val jog4Silver: Int,
                            val jog4Bronze: Int)
                    //val partidas = HashMap<String, Partida>()
                    //partidas.put("$key", Partida(true, true,false,false,0,0))
                    //myRef.setValue(partidas)

                    myRef.child("$key").setValue(Partida(text1!!.text as String,text2!!.text as String,text3!!.text as String,text4!!.text as String,0,0))


                    val refHall = database.getReference("hall")

                    refHall.addListenerForSingleValueEvent(object : ValueEventListener {
                        override fun onDataChange(dataSnapshot: DataSnapshot) {
                            if (dataSnapshot.hasChild(jog1hash)) {
                                var goldMedal1 = dataSnapshot.child("$jog1hash").child("golden").getValue(Long::class.java)
                                var silverMedal1 = dataSnapshot.child("$jog1hash").child("silver").getValue(Long::class.java)
                                var bronzeMedal1 = dataSnapshot.child("$jog1hash").child("bronze").getValue(Long::class.java)
                                //val jog1Medals = "$goldMedal - $silverMedal - $bronzeMedal"
                                Log.d("medalhas retornada",""+goldMedal1)
                                if (goldMedal1 != null && goldMedal1 > 0 || goldMedal1 != null && goldMedal1 < 0) {
                                    goldMedal1 = goldMedal1?.times(-1)
                                }
                                if (silverMedal1 != null && silverMedal1 > 0 || silverMedal1 != null && silverMedal1 < 0) {
                                    silverMedal1 = silverMedal1?.times(-1)
                                }
                                if (bronzeMedal1 != null && bronzeMedal1 > 0 || bronzeMedal1 != null && bronzeMedal1 < 0) {
                                    bronzeMedal1 = bronzeMedal1?.times(-1)
                                }
                                myRef.child("$key").child("jog1gold").setValue(goldMedal1)
                                myRef.child("$key").child("jog1silver").setValue(silverMedal1)
                                myRef.child("$key").child("jog1bronze").setValue(bronzeMedal1)

                            } else {
                                myRef.child("$key").child("jog1gold").setValue(0)
                                myRef.child("$key").child("jog1silver").setValue(0)
                                myRef.child("$key").child("jog1bronze").setValue(0)
                            }
                            if (dataSnapshot.hasChild(jog2hash)) {
                                var goldMedal2 = dataSnapshot.child("$jog2hash").child("golden").getValue(Long::class.java)
                                var silverMedal2 = dataSnapshot.child("$jog2hash").child("silver").getValue(Long::class.java)
                                var bronzeMedal2 = dataSnapshot.child("$jog2hash").child("bronze").getValue(Long::class.java)
                                Log.d("medalha retornada",""+goldMedal2)
                                if (goldMedal2 != null && goldMedal2 > 0 || goldMedal2 != null && goldMedal2 < 0) {
                                    goldMedal2 = goldMedal2?.times(-1)
                                }
                                if (silverMedal2 != null && silverMedal2 > 0 || silverMedal2 != null && silverMedal2 < 0) {
                                    silverMedal2 = silverMedal2?.times(-1)
                                }
                                if (bronzeMedal2 != null && bronzeMedal2 > 0 || bronzeMedal2 != null && bronzeMedal2 < 0) {
                                    bronzeMedal2 = bronzeMedal2?.times(-1)
                                }
                                myRef.child("$key").child("jog2gold").setValue(goldMedal2)
                                myRef.child("$key").child("jog2silver").setValue(silverMedal2)
                                myRef.child("$key").child("jog2bronze").setValue(bronzeMedal2)

                            } else {
                                myRef.child("$key").child("jog2gold").setValue(0)
                                myRef.child("$key").child("jog2silver").setValue(0)
                                myRef.child("$key").child("jog2bronze").setValue(0)
                            }
                            if (dataSnapshot.hasChild(jog3hash)) {
                                var goldMedal3 = dataSnapshot.child("$jog3hash").child("golden").getValue(Long::class.java)
                                var silverMedal3 = dataSnapshot.child("$jog3hash").child("silver").getValue(Long::class.java)
                                var bronzeMedal3 = dataSnapshot.child("$jog3hash").child("bronze").getValue(Long::class.java)
                                Log.d("medalha retornada",""+goldMedal3)
                                if (goldMedal3 != null && goldMedal3 > 0 || goldMedal3 != null && goldMedal3 < 0) {
                                    goldMedal3 = goldMedal3?.times(-1)
                                }
                                if (silverMedal3 != null && silverMedal3 > 0 || silverMedal3 != null && silverMedal3 < 0) {
                                    silverMedal3 = silverMedal3?.times(-1)
                                }
                                if (bronzeMedal3 != null && bronzeMedal3 > 0 || bronzeMedal3 != null && bronzeMedal3 < 0) {
                                    bronzeMedal3 = bronzeMedal3?.times(-1)
                                }
                                myRef.child("$key").child("jog3gold").setValue(goldMedal3)
                                myRef.child("$key").child("jog3silver").setValue(silverMedal3)
                                myRef.child("$key").child("jog3bronze").setValue(bronzeMedal3)

                            } else {
                                myRef.child("$key").child("jog3gold").setValue(0)
                                myRef.child("$key").child("jog3silver").setValue(0)
                                myRef.child("$key").child("jog3bronze").setValue(0)
                            }
                            if (dataSnapshot.hasChild(jog4hash)) {
                                var goldMedal4 = dataSnapshot.child("$jog4hash").child("golden").getValue(Long::class.java)
                                var silverMedal4 = dataSnapshot.child("$jog4hash").child("silver").getValue(Long::class.java)
                                var bronzeMedal4 = dataSnapshot.child("$jog4hash").child("bronze").getValue(Long::class.java)
                                Log.d("medalha retornada",""+goldMedal4)
                                if (goldMedal4 != null && goldMedal4 > 0 || goldMedal4 != null && goldMedal4 < 0) {
                                    goldMedal4 = goldMedal4?.times(-1)
                                }
                                if (silverMedal4 != null && silverMedal4 > 0 || silverMedal4 != null && silverMedal4 < 0) {
                                    silverMedal4 = silverMedal4?.times(-1)
                                }
                                if (bronzeMedal4 != null && bronzeMedal4 > 0 || bronzeMedal4 != null && bronzeMedal4 < 0) {
                                    bronzeMedal4 = bronzeMedal4?.times(-1)
                                }
                                myRef.child("$key").child("jog4gold").setValue(goldMedal4)
                                myRef.child("$key").child("jog4silver").setValue(silverMedal4)
                                myRef.child("$key").child("jog4bronze").setValue(bronzeMedal4)

                            } else {
                                myRef.child("$key").child("jog4gold").setValue(0)
                                myRef.child("$key").child("jog4silver").setValue(0)
                                myRef.child("$key").child("jog4bronze").setValue(0)
                            }
                            //myRef.child("$key").setValue(Medals(goldMedal1 as Int, silverMedal1 as Int, bronzeMedal1 as Int))
                            //val nome2 = dataSnapshot.child("$jog2hash").getValue(String::class.java)
                            //val nome3 = dataSnapshot.child("$jog3hash").getValue(String::class.java)
                            //val nome4 = dataSnapshot.child("$jog4hash").getValue(String::class.java)
                        }
                        override fun onCancelled(databaseError: DatabaseError) {
                            // ...
                        }
                    }) // end of listener


                    //Toast.makeText(this, "asdf", Toast.LENGTH_SHORT).show()
                    val intent = Intent(this@ChamaPartida, DisplayMessageActivity::class.java)
                    val message = "$key"
                    listParametrosPartida.add("$key" )
                    listParametrosPartida.add(text1!!.text as String)
                    listParametrosPartida.add(text2!!.text as String)
                    listParametrosPartida.add(text3!!.text as String)
                    listParametrosPartida.add(text4!!.text as String)

                    //intent.putStringArrayListExtra(EXTRA_MESSAGE, listParametrosPartida)
                    intent.putExtra(EXTRA_MESSAGE, message)
                    /*intent.putExtra(EXTRA_JOG2, jog2)
                    intent.putExtra(EXTRA_JOG3, jog3)
                    intent.putExtra(EXTRA_JOG4, jog4)*/
                    startActivity(intent)

                    val myReff = database.getReference("ranking")
                    val myRefuser = database.getReference("usuarios")

                    //retrieveMedals()

                    /*myRefuser.addListenerForSingleValueEvent(object : ValueEventListener {
                        override fun onDataChange(dataSnapshot: DataSnapshot) {
                            if (dataSnapshot.hasChild(jog1hash)) {
                                val nome1 = dataSnapshot.child("$jog1hash").getValue(String::class.java)
                            }
                            if (dataSnapshot.hasChild(jog2hash)) {
                                val nome2 = dataSnapshot.child("$jog2hash").getValue(String::class.java)
                            }
                            if (dataSnapshot.hasChild(jog3hash)) {
                                val nome3 = dataSnapshot.child("$jog3hash").getValue(String::class.java)
                            }
                            if (dataSnapshot.hasChild(jog4hash)) {
                                val nome4 = dataSnapshot.child("$jog4hash").getValue(String::class.java)
                            }
                        }
                        override fun onCancelled(databaseError: DatabaseError) {
                            // ...
                        }
                    })*/
                    //val partidas = HashMap<String, Partida>()
                    //partidas.put("$key", Partida(true, true,false,false,0,0))
                    //myRef.setValue(partidas)
                    myReff.addListenerForSingleValueEvent(object : ValueEventListener {
                        override fun onDataChange(dataSnapshot: DataSnapshot) {
                            if (dataSnapshot.hasChild(jog1hash)) {
                            }
                            else{
                                myReff.child(jog1hash).child("pontos").setValue(0)
                                myReff.child(jog1hash).child("placarpro").setValue(0)
                                myReff.child(jog1hash).child("placarcontra").setValue(0)
                                myReff.child(jog1hash).child("partidaganha").setValue(0)
                                myReff.child(jog1hash).child("partidaperdida").setValue(0)
                                myReff.child(jog1hash).child("capotepro").setValue(0)
                                myReff.child(jog1hash).child("capotecontra").setValue(0)
                                myReff.child(jog1hash).child("nome").setValue(text1!!.text as String)
                            }

                            if (dataSnapshot.hasChild(jog2hash)) {
                            }
                            else{
                                myReff.child(jog2hash).child("pontos").setValue(0)
                                myReff.child(jog2hash).child("placarpro").setValue(0)
                                myReff.child(jog2hash).child("placarcontra").setValue(0)
                                myReff.child(jog2hash).child("partidaganha").setValue(0)
                                myReff.child(jog2hash).child("partidaperdida").setValue(0)
                                myReff.child(jog2hash).child("capotepro").setValue(0)
                                myReff.child(jog2hash).child("capotecontra").setValue(0)
                                myReff.child(jog2hash).child("nome").setValue(text2!!.text as String)
                            }

                            if (dataSnapshot.hasChild(jog3hash)) {
                            }
                            else{
                                myReff.child(jog3hash).child("pontos").setValue(0)
                                myReff.child(jog3hash).child("placarpro").setValue(0)
                                myReff.child(jog3hash).child("placarcontra").setValue(0)
                                myReff.child(jog3hash).child("partidaganha").setValue(0)
                                myReff.child(jog3hash).child("partidaperdida").setValue(0)
                                myReff.child(jog3hash).child("capotepro").setValue(0)
                                myReff.child(jog3hash).child("capotecontra").setValue(0)
                                myReff.child(jog3hash).child("nome").setValue(text3!!.text as String)
                            }

                            if (dataSnapshot.hasChild(jog4hash)) {
                            }
                            else{
                                myReff.child(jog4hash).child("pontos").setValue(0)
                                myReff.child(jog4hash).child("placarpro").setValue(0)
                                myReff.child(jog4hash).child("placarcontra").setValue(0)
                                myReff.child(jog4hash).child("partidaganha").setValue(0)
                                myReff.child(jog4hash).child("partidaperdida").setValue(0)
                                myReff.child(jog4hash).child("capotepro").setValue(0)
                                myReff.child(jog4hash).child("capotecontra").setValue(0)
                                myReff.child(jog4hash).child("nome").setValue(text4!!.text as String)
                            }
                        }
                        override fun onCancelled(databaseError: DatabaseError) {
                            // ...
                        }
                    })

                    finish()
                }
                return true
            }

            else -> return super.onOptionsItemSelected(item)
        }
    }

    /*
    data class jogMedals(
            val jog1Gold: Int,
            val jog1Silver: Int,
            val jog1Bronze: Int,
            val jog2Gold: Int,
            val jog2Silver: Int,
            val jog2Bronze: Int,
            val jog3Gold: Int,
            val jog3Silver: Int,
            val jog3Bronze: Int,
            val jog4Gold: Int,
            val jog4Silver: Int,
            val jog4Bronze: Int)

    private var goldMedal1 = null

    private fun retrieveMedals() {

        val jog1hash = Base64Custom.codificarBase64(text1!!.text as String)
        val jog2hash = Base64Custom.codificarBase64(text2!!.text as String)
        val jog3hash = Base64Custom.codificarBase64(text3!!.text as String)
        val jog4hash = Base64Custom.codificarBase64(text4!!.text as String)

        Log.d("UID",jog1hash)

        val database = FirebaseDatabase.getInstance()
        val refHall = database.getReference("hall")

        refHall.addListenerForSingleValueEvent(object : ValueEventListener {
    override fun onDataChange(dataSnapshot: DataSnapshot) {
        if (dataSnapshot.hasChild(jog1hash)) {
            val goldMedal1 = dataSnapshot.child("$jog1hash").child("golden").getValue(Long::class.java)
            val silverMedal = dataSnapshot.child("$jog1hash").child("silver").getValue(Long::class.java)
            val bronzeMedal = dataSnapshot.child("$jog1hash").child("bronze").getValue(Long::class.java)
            //val jog1Medals = "$goldMedal - $silverMedal - $bronzeMedal"
            Log.d("medalhas retornada",""+goldMedal1)
        } else {
            // return 0 - 0 - 0
        }
        if (dataSnapshot.hasChild(jog2hash)) {
            val goldMedal = dataSnapshot.child("$jog2hash").child("golden").getValue(Long::class.java)
            val silverMedal = dataSnapshot.child("$jog2hash").child("silver").getValue(Long::class.java)
            val bronzeMedal = dataSnapshot.child("$jog2hash").child("bronze").getValue(Long::class.java)
            Log.d("medalha retornada",""+goldMedal)
        } else {
            // return 0 - 0 - 0
        }
        if (dataSnapshot.hasChild(jog3hash)) {
            val goldMedal = dataSnapshot.child("$jog3hash").child("golden").getValue(Long::class.java)
            val silverMedal = dataSnapshot.child("$jog3hash").child("silver").getValue(Long::class.java)
            val bronzeMedal = dataSnapshot.child("$jog3hash").child("bronze").getValue(Long::class.java)
            Log.d("medalha retornada",""+goldMedal)
        } else {
            // return 0 - 0 - 0
        }
        if (dataSnapshot.hasChild(jog4hash)) {
            val goldMedal = dataSnapshot.child("$jog4hash").child("golden").getValue(Long::class.java)
            val silverMedal = dataSnapshot.child("$jog4hash").child("silver").getValue(Long::class.java)
            val bronzeMedal = dataSnapshot.child("$jog4hash").child("bronze").getValue(Long::class.java)
            Log.d("medalha retornada",""+goldMedal)
        } else {
            // return 0 - 0 - 0
        }
        //val nome2 = dataSnapshot.child("$jog2hash").getValue(String::class.java)
        //val nome3 = dataSnapshot.child("$jog3hash").getValue(String::class.java)
        //val nome4 = dataSnapshot.child("$jog4hash").getValue(String::class.java)
    }
    override fun onCancelled(databaseError: DatabaseError) {
        // ...
    }
    })
        // return array of Strings containing medals for each player

        Log.d("medalha return",""+goldMedal1)
        Log.d("medalha return",""+goldMedal1)
        //return jogMedals(jog1Gold = goldMedal1)
    }*/


}