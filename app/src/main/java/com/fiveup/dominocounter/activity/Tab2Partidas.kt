package com.fiveup.dominocounter.activity


/**
 * Created by rigel on 18/11/17.
 */

import android.os.Bundle
import android.support.v4.app.Fragment
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ListView
import com.fiveup.dominocounter.R
import com.fiveup.dominocounter.adapter.AdapterTab2
import com.fiveup.dominocounter.adapter.AdapterTab2Kt
import com.fiveup.dominocounter.config.ConfiguracaoFirebase
import com.fiveup.dominocounter.model.Tab2
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.ValueEventListener
import java.util.*


class Tab2Partidas : Fragment(){

    var listV_tab2: ListView? = null
    private var arrayAdapterTab2: ArrayAdapter<*>? = null
    private var valueEventListenerPartidas: ValueEventListener? = null
    private var listPartidas: ArrayList<Tab2>? = null
    private var databaseReference: DatabaseReference? = null
    private var databaseReference2: DatabaseReference? = null
    var adapter: AdapterTab2Kt? = null


    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        val rootView = inflater.inflate(R.layout.tab2partidas, container, false)

        listV_tab2 = rootView?.findViewById<ListView>(R.id.listV_dados)

        listPartidas = ArrayList<Tab2>()

        arrayAdapterTab2 = AdapterTab2(activity, listPartidas)

        listV_tab2?.adapter = arrayAdapterTab2;

        Log.d("Tab2", "Entrou tab 2")

        databaseReference = ConfiguracaoFirebase.getFirebase()
                .child("partidas")

        eventoDatabase()

        return rootView

        /*databaseReference = ConfiguracaoFirebase.getFirebase()
                .child("partidas")
                .child("-KzRKANRRYhwCdaMjplI").child("eles")
        databaseReference2 = ConfiguracaoFirebase.getFirebase()
                .child("partidas")
                .child("-KzRKANRRYhwCdaMjplI").child("nos")*/

    }

    private fun eventoDatabase() {


        //Log.d("Valor",identificadorUsuarioLogado);
        Log.d("Tab2", "aqiu chegiu")

        valueEventListenerPartidas = object : ValueEventListener {
            override fun onDataChange(dataSnapshot: DataSnapshot) {
                listPartidas?.clear()
                Log.d("Tab2", "entrou")
                for (objSnapshot in dataSnapshot.children) {
                    Log.d("Tab2", "entrou2")
                    val e = objSnapshot.getValue(Tab2::class.java)
           //         Log.d("PLacar", ""+ e?.placar1)
           //         Log.d("PLacar", e?.placar2)
                    if (e != null) {
                        listPartidas?.add(e)
                    }
                }
                //listV_dados.setAdapter(arrayAdapterEvento);
                arrayAdapterTab2?.notifyDataSetChanged()
                Log.d("Ciclo", "aqiu passou")
            }

            override fun onCancelled(databaseError: DatabaseError) {

            }
        }

        //databaseReference.child("eventos").child(identificadorUsuarioLogado).addValueEventListener(valueEventListenerEventos);

    }

    override fun onStart() {
        super.onStart()
        databaseReference?.addValueEventListener(valueEventListenerPartidas)
        Log.i("Ciclo", "onStart")
    }

    override fun onStop() {
        super.onStop()
        databaseReference?.removeEventListener(valueEventListenerPartidas)
        Log.i("Ciclo", "onStop")
    }


    /*override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Read from the database
        val database = FirebaseDatabase.getInstance()
        val myRef = database.getReference("partidas").child("-KzRKANRRYhwCdaMjplI").child("eles").child("pontuacao")
        myRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(dataSnapshot: DataSnapshot) {
                // This method is called once with the initial value and again
                // whenever data at this location is updated.
                val value = dataSnapshot.getValue(String::class.java)
                partida1.text = "Eles $value ---listview aqui"
            }

            override fun onCancelled(error: DatabaseError) {
                // Failed to read value
                //Log.w(TAG, "Failed to read value.", error.toException())
            }
        })

        val myRef1 = database.getReference("partidas").child("-KzRKANRRYhwCdaMjplI").child("nos").child("pontuacao")
        myRef1.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(dataSnapshot: DataSnapshot) {
                // This method is called once with the initial value and again
                // whenever data at this location is updated.
                val value = dataSnapshot.getValue(String::class.java)
                partida2.text = "Nós $value"
            }

            override fun onCancelled(error: DatabaseError) {
                // Failed to read value
                //Log.w(TAG, "Failed to read value.", error.toException())
            }
        })

        }*/
}