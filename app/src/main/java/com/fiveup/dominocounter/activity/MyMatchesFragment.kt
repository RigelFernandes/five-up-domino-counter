package com.fiveup.dominocounter.activity

import android.content.Context
import android.content.SharedPreferences
import android.net.Uri
import android.os.Bundle
import android.support.v4.app.Fragment
import android.support.v7.widget.LinearLayoutManager
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup

import com.fiveup.dominocounter.R
import com.fiveup.dominocounter.config.ConfiguracaoFirebase
import com.fiveup.dominocounter.model.Tab2
import com.fiveup.dominocounter.view.MatchItemRow
import com.google.firebase.database.ChildEventListener
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.xwray.groupie.GroupAdapter
import com.xwray.groupie.ViewHolder
import kotlinx.android.synthetic.main.fragment_my_matches.view.*

class MyMatchesFragment : Fragment() {

    val TAG = "MyMatchesFragment"

    val userAuth = ConfiguracaoFirebase.getFirebaseAutenticacao().currentUser

    val emailUser = userAuth?.email

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        // Inflate the layout for this fragment
        val rootView = inflater.inflate(R.layout.fragment_my_matches, container, false)

        prefs = this.activity?.getSharedPreferences(PREFS_FILENAME, Context.MODE_PRIVATE)

        rootView.recyclerview_my_matches.adapter = adapter

        rootView.recyclerview_my_matches.layoutManager = LinearLayoutManager(activity)

        fetchMyMatches()

        return rootView
    }

    val PREFS_FILENAME = "com.fiveup.dominocounter.prefs"
    var prefs: SharedPreferences? = null
    var aux = String()
    val myMatchesMap = HashMap<String,Tab2>()
    val adapter = GroupAdapter<ViewHolder>()

    private fun refreshRecyclerViewMatches() {
        adapter.clear()
        val sortedMap = myMatchesMap.toSortedMap(compareBy {myMatchesMap[it]!!.tsinicial})
        sortedMap.values.forEach() {
            adapter.add(MatchItemRow(it))
        }
    }

    private fun fetchMyMatches() {
        val keyChampionship = prefs!!.getString("keyChampionship","DEFAULT")
        if (keyChampionship == "DEFAULT" || keyChampionship != aux) {
            adapter.clear()
            Log.d(TAG,"adapter.clear() -> DEFAULT ou Key diferente da antiga: "+keyChampionship)
        }
        aux = keyChampionship
        if (keyChampionship != "DEFAULT") {
            val ref = FirebaseDatabase.getInstance().getReference("/championship/$keyChampionship/partidas").orderByChild("tsinicial")
            ref.addChildEventListener(object : ChildEventListener {
                override fun onChildAdded(p0: DataSnapshot?, p1: String?) {
                    val match = p0!!.getValue(Tab2::class.java) ?: return
                    Log.d(TAG, "email $emailUser")
                    if (match.jogador1 == emailUser ||
                            match.jogador2 == emailUser ||
                            match.jogador3 == emailUser ||
                            match.jogador4 == emailUser) {
                        myMatchesMap[p0.key!!] = match
                        refreshRecyclerViewMatches()
                        Log.d(TAG, "eh do ususario $emailUser onChildAdded")
                    }
                }

                override fun onChildChanged(p0: DataSnapshot?, p1: String?) {
                    val match = p0!!.getValue(Tab2::class.java) ?: return
                    if (match.jogador1 == emailUser ||
                            match.jogador2 == emailUser ||
                            match.jogador3 == emailUser ||
                            match.jogador4 == emailUser) {
                        myMatchesMap[p0.key!!] = match
                        refreshRecyclerViewMatches()
                        Log.d(TAG, "eh do ususario $emailUser onChildChanged")
                    }
                }

                override fun onChildRemoved(p0: DataSnapshot?) {
                    val match = p0!!.getValue(Tab2::class.java) ?: return
                    if (match.jogador1 == emailUser ||
                            match.jogador2 == emailUser ||
                            match.jogador3 == emailUser ||
                            match.jogador4 == emailUser) {
                        myMatchesMap.remove(p0.key) ?: return
                        refreshRecyclerViewMatches()
                        Log.d(TAG, "eh do ususario $emailUser onChildRemoved")
                    }
                }

                override fun onChildMoved(p0: DataSnapshot?, p1: String?) {

                }

                override fun onCancelled(p0: DatabaseError?) {

                }
            })
        }
    }
}