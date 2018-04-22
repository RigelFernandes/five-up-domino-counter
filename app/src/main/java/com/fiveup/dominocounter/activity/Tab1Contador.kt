package com.fiveup.dominocounter.activity

import android.support.v4.app.Fragment
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ListView
import com.fiveup.dominocounter.R
import com.fiveup.dominocounter.adapter.AdapterTab2
import com.fiveup.dominocounter.config.ConfiguracaoFirebase
import com.fiveup.dominocounter.model.Tab2
import com.fiveup.dominocounter.model.Usuario
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.*
import kotlinx.android.synthetic.main.tab1contador.*
import java.util.ArrayList

class Tab1Contador : Fragment(){

    private var usuarioAutenticacao: FirebaseAuth? = null
    var listV_tab2: ListView? = null
    private var arrayAdapterTab2: ArrayAdapter<*>? = null
    private var valueEventListenerPartidas: ValueEventListener? = null
    private var listPartidas: ArrayList<Tab2>? = null
    private var databaseReference: DatabaseReference? = null
    private var usuario: Usuario? = null
    private var userAux: String? = null


    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        Log.d("Tab1", "Entrou tab 1")
        val rootView = inflater.inflate(R.layout.tab1contador, container, false)

        usuarioAutenticacao = ConfiguracaoFirebase.getFirebaseAutenticacao()

        var user = usuarioAutenticacao!!.currentUser;
        Log.d("teste", user?.displayName);
        Log.d("teste", user?.email);

        userAux =  user?.email

        Log.d("testecontador1",userAux);

        listV_tab2 = rootView?.findViewById<ListView>(R.id.listV_dadostab1)

        listPartidas = ArrayList<Tab2>()

        arrayAdapterTab2 = AdapterTab2(activity, listPartidas)

        listV_tab2?.adapter = arrayAdapterTab2;

        Log.d("Tab2", "Entrou tab 2")

        databaseReference = ConfiguracaoFirebase.getFirebase()
                .child("partidas")

        eventoDatabase()

        return rootView


    }

    private fun eventoDatabase() {

        valueEventListenerPartidas = object : ValueEventListener {
            override fun onDataChange(dataSnapshot: DataSnapshot) {
                listPartidas?.clear()
                Log.d("Tab2", "entrou")
                for (objSnapshot in dataSnapshot.children) {
                    val e = objSnapshot.getValue(Tab2::class.java)
                    //         Log.d("PLacar", ""+ e?.placar1)
                    Log.d("timestamp inicial", e?.tsinicial.toString())
                    if (e != null) {
                        if(e.jogador1 == userAux ||
                                e.jogador2 == userAux ||
                                e.jogador3 == userAux ||
                                e.jogador4 == userAux )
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
        databaseReference?.orderByChild("tsinicial")?.addValueEventListener(valueEventListenerPartidas)
        Log.i("Ciclo", "onStart")
    }

    override fun onStop() {
        super.onStop()
        databaseReference?.removeEventListener(valueEventListenerPartidas)
        Log.i("Ciclo", "onStop")
    }


}