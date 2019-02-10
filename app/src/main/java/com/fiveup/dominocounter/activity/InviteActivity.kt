package com.fiveup.dominocounter.activity

import android.content.Intent
import android.content.SharedPreferences
import android.net.sip.SipSession
import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import android.provider.ContactsContract
import android.support.annotation.IntegerRes
import android.support.design.widget.Snackbar
import android.support.v7.widget.LinearLayoutManager
import android.util.Log
import android.view.Menu
import android.support.v7.widget.SearchView
import com.fiveup.dominocounter.R
import com.fiveup.dominocounter.model.Usuario
import com.fiveup.dominocounter.view.InviteRow
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.xwray.groupie.GroupAdapter
import com.xwray.groupie.ViewHolder
import kotlinx.android.synthetic.main.activity_invite.*

class InviteActivity : AppCompatActivity() {

    private val TAG = "InviteActivity"
    val PREFS_FILENAME = "com.fiveup.dominocounter.prefs"
    var prefs: SharedPreferences? = null
    val adapter = GroupAdapter<ViewHolder>()
    var myPlayersMap = HashMap<String,Usuario>()
    var usuu = Usuario()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_invite)

        prefs = this.getSharedPreferences(PREFS_FILENAME,android.content.Context.MODE_PRIVATE)

        recyclerview_invite.adapter = adapter

        recyclerview_invite.layoutManager = LinearLayoutManager(this)

        fab.setOnClickListener { _ ->

            val keyChampionship = prefs!!.getString("keyChampionship","DEFAULT")

            val ref = FirebaseDatabase.getInstance().getReference("championship/$keyChampionship/usuarios")

            ref.addListenerForSingleValueEvent(object : ValueEventListener {
                override fun onDataChange(p0: DataSnapshot?) {
                    val participantes = p0?.childrenCount!!.toInt()
                    val restante = 4 - participantes
                    Log.d(TAG, "$participantes")
                    if(participantes>3) {
                        val intent = Intent(this@InviteActivity, ChamaPartida::class.java)
                        startActivity(intent)
                    } else {
                        Snackbar.make(fab, "Invite more $restante players to start a match", Snackbar.LENGTH_LONG)
                                .setAction("Action", null).show()
                    }

                }
                override fun onCancelled(p0: DatabaseError?) {

                }
            })

        }

    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_invite, menu)
        Log.d(TAG,"createOptionMenu")
        // Retrieve the SearchView and plug it into SearchManager
        val searchItem = menu?.findItem(R.id.action_search)
        Log.d(TAG,"PrepareOptionMenu item: "+searchItem)
        val searchView = searchItem?.actionView as SearchView
        Log.d(TAG,"PrepareOptionMenu view: "+searchView)
        searchView.setQueryHint("Search using email")
        searchView.setIconifiedByDefault(false)
        searchPlayers(searchView)
        return super.onCreateOptionsMenu(menu)
    }

    override fun onPrepareOptionsMenu(menu: Menu?): Boolean {
        Log.d(TAG,"PrepareOptionMenu")
        //val searchItem = menu?.findItem(R.id.action_search)
        return super.onPrepareOptionsMenu(menu)
    }

    private fun refreshPlayerRow() {
        adapter.clear()
        adapter.add(InviteRow(this,usuu))
    }

    private fun searchPlayers(searchView: SearchView) {
        Log.d(TAG,"searchPlayers")
        //val keyChampionship = prefs!!.getString("keyChampionship","DEFAULT")

        searchView.setOnQueryTextListener (object: SearchView.OnQueryTextListener {
            override fun onQueryTextChange(newText: String?): Boolean {
                Log.d(TAG,"searchPlayers modificou: " +newText)
                val ref = FirebaseDatabase.getInstance().getReference("usuarios")
                ref.addListenerForSingleValueEvent(object : ValueEventListener {
                    override fun onDataChange(p0: DataSnapshot?) {
                        /*for (user in p0!!.children) {
                            val p = user.getValue(Usuario::class.java)
                            adapter.add(InviteRow(p!!))
                        }*/
                        val user = p0!!.children
                        user.forEach {
                            val usu = it.getValue(Usuario::class.java)
                            if (usu?.email.equals(newText,ignoreCase = true)) {
                                myPlayersMap[it.key!!] = usu!!
                                usuu = usu
                                refreshPlayerRow()
                                /*adapter.clear()
                                adapter.add(InviteRow(usu!!))*/
                            } /*else {
                                adapter.clear()
                            }*/
                            Log.d(TAG,it.toString())
                        }
                    }
                    override fun onCancelled(p0: DatabaseError?) {
                    }
                })

                //TODO filtrar jogadores por nome, nickname e email para adicionar os players
                // cada linha deve ter o avatar, nome do jogador
                // e um icone para adicionar o jogador da linha ao novo
                // campeonato...
                return false
            }
            override fun onQueryTextSubmit(query: String?): Boolean {
                Log.d(TAG,"searchPlayers submeteu: "+query)
                // task HERE
                return false
            }
        })
    }
}