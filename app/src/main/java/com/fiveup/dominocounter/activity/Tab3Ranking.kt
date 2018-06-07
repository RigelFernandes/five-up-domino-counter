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
import com.fiveup.dominocounter.adapter.AdapterRanking
import com.fiveup.dominocounter.config.ConfiguracaoFirebase
import com.fiveup.dominocounter.model.Ranking
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.ValueEventListener
import java.util.*

class Tab3Ranking : Fragment(){
    var listV_ranking: ListView? = null
    private var arrayAdapterRanking: ArrayAdapter<*>? = null
    private var valueEventListenerRanking: ValueEventListener? = null
    private var listRanking: ArrayList<Ranking>? = null
    private var databaseReference: DatabaseReference? = null


    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        val rootView = inflater.inflate(R.layout.tab3ranking, container, false)

        listV_ranking = rootView?.findViewById<ListView>(R.id.listV_ranking)

        listRanking = ArrayList<Ranking>()

        arrayAdapterRanking = AdapterRanking(activity, listRanking)

        listV_ranking?.adapter = arrayAdapterRanking;

        Log.d("Tab3", "Entrou tab 3")

        databaseReference = ConfiguracaoFirebase.getFirebase()
                .child("ranking")

        eventoDatabase()
        return rootView
    }

    private fun eventoDatabase() {

        valueEventListenerRanking    = object : ValueEventListener {
            override fun onDataChange(dataSnapshot: DataSnapshot) {
                listRanking?.clear()
                Log.d("Ranking", "entrou")
                for (objSnapshot in dataSnapshot.children) {
                    val e = objSnapshot.getValue(Ranking::class.java)
                    if (e != null) {
                        e.pontos = e.pontos * -1
                        e.capotepro = (e.capotepro + e.capotecontra) * -1
                        e.partidaganha = e.partidaganha / (e.partidaganha + e.partidaperdida)
                        e.placarpro = (e.placarpro + e.placarcontra) * -1
                        //TODO manipular dados obtidos (partidas ganhas / total de partidas) e inserir novo valor no datasnapshot (variável 'e')
                    };

                    databaseReference?.child("teste2")
                    Log.d("ValorRanking", ""+ e?.pontos)
                    //         Log.d("PLacar", e?.placar2)
                    if (e != null) {
                        listRanking?.add(e)
                    }
                }
                //listV_dados.setAdapter(arrayAdapterEvento);
                arrayAdapterRanking?.notifyDataSetChanged()
                Log.d("Ciclo", "aqiu passou")
            }

            override fun onCancelled(databaseError: DatabaseError) {

            }
        }

        //databaseReference.child("eventos").child(identificadorUsuarioLogado).addValueEventListener(valueEventListenerEventos);

    }

    override fun onStart() {
        super.onStart()
        databaseReference?.orderByChild("pontos")?.addValueEventListener(valueEventListenerRanking)
        Log.i("Ciclo", "onStart")
    }

    override fun onStop() {
        super.onStop()
        databaseReference?.removeEventListener(valueEventListenerRanking)
        Log.i("Ciclo", "onStop")
    }


}