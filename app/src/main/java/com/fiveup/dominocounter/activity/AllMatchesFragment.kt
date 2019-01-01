package com.fiveup.dominocounter.activity

import android.app.Activity
import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.os.SystemClock
import android.support.v4.app.Fragment
import android.support.v7.widget.LinearLayoutManager
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup

import com.fiveup.dominocounter.R
import com.fiveup.dominocounter.help.Base64Custom
import com.fiveup.dominocounter.model.Tab2
import com.fiveup.dominocounter.model.Usuario
import com.fiveup.dominocounter.view.MatchItemRow
import com.google.firebase.database.*
import com.squareup.picasso.Picasso
import com.xwray.groupie.GroupAdapter
import com.xwray.groupie.Item
import com.xwray.groupie.ViewHolder
import kotlinx.android.synthetic.main.fragment_all_matches.view.*
import kotlinx.android.synthetic.main.lista_tab2.view.*
import java.text.SimpleDateFormat
import java.util.*
import java.util.concurrent.TimeUnit

class AllMatchesFragment() : Fragment() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        // Inflate the layout for this fragment
        val rootView = inflater.inflate(R.layout.fragment_all_matches, container, false)

        prefs = this.activity?.getSharedPreferences(PREFS_FILENAME, Context.MODE_PRIVATE)

        rootView.recyclerview_all_matches.adapter = adapter

        rootView.recyclerview_all_matches.layoutManager = LinearLayoutManager(activity)

        fetchMatches()

        return rootView
    }

    val PREFS_FILENAME = "com.fiveup.dominocounter.prefs"
    var prefs: SharedPreferences? = null
    var aux = String()
    val TAG = "AllMatchesFragment"
    val allMatchesMap = HashMap<String, Tab2>()
    val adapter = GroupAdapter<ViewHolder>()

    private fun refreshRecyclerViewMatches() {
        adapter.clear()
        //sort
        val sortedMap = allMatchesMap.toSortedMap(compareBy {allMatchesMap[it]!!.tsinicial})
        sortedMap.values.forEach() {
            adapter.add(MatchItemRow(it))
        }
    }

    private fun fetchMatches() {
        val keyChampionship = prefs!!.getString("keyChampionship","DEFAULT")
        if (keyChampionship == "DEFAULT" || keyChampionship != aux) {
            adapter.clear()
            Log.d(TAG,"adapter.clear() -> DEFAULT ou Key diferente da antiga: "+keyChampionship)
        }
        aux = keyChampionship
        if (keyChampionship != "DEFAULT") {
        val ref = FirebaseDatabase.getInstance().getReference("/championship/$keyChampionship/partidas").orderByChild("tsinicial")
        ref.addChildEventListener(object: ChildEventListener {

            override fun onChildAdded(p0: DataSnapshot?, p1: String?) {
                val match = p0!!.getValue(Tab2::class.java) ?: return
                allMatchesMap[p0.key!!] = match
                refreshRecyclerViewMatches()
                Log.d("AllMatchesFragment","key incluida: $p0.key")
            }
            override fun onChildChanged(p0: DataSnapshot?, p1: String?) {
                val match = p0!!.getValue(Tab2::class.java) ?: return
                allMatchesMap[p0.key!!] = match
                refreshRecyclerViewMatches()
                Log.d("AllMatchesFragment","key alterada: $p0.key")
            }
            override fun onChildRemoved(p0: DataSnapshot?) {
                allMatchesMap.remove(p0!!.key!!) ?: return
                Log.d("AllMatchesFragment","key removida: $p0.key")
                refreshRecyclerViewMatches()
            }
            override fun onChildMoved(p0: DataSnapshot?, p1: String?) {

            }
            override fun onCancelled(p0: DatabaseError?) {

            }
        })
        }
    }
}