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
import com.fiveup.dominocounter.adapter.AdapterHall
import com.fiveup.dominocounter.config.ConfiguracaoFirebase
import com.fiveup.dominocounter.model.Hall
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.ValueEventListener
import java.util.*

class Tab4Hall : Fragment(){
    var listV_hall: ListView? = null
    private var arrayAdapterHall: ArrayAdapter<*>? = null
    private var valueEventListenerHall: ValueEventListener? = null
    private var listHall: ArrayList<Hall>? = null
    private var databaseReference: DatabaseReference? = null


    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        val rootView = inflater.inflate(R.layout.tab4hall, container, false)

        listV_hall = rootView?.findViewById<ListView>(R.id.listV_hall)

        listHall = ArrayList<Hall>()



        arrayAdapterHall = AdapterHall(activity, listHall)

        listV_hall?.adapter = arrayAdapterHall;

        Log.d("Tab3", "Entrou tab 3")

        databaseReference = ConfiguracaoFirebase.getFirebase()
                .child("hall")

        eventoDatabase()
        return rootView
    }

    private fun eventoDatabase() {

        valueEventListenerHall    = object : ValueEventListener {
            override fun onDataChange(dataSnapshot: DataSnapshot) {
                listHall?.clear()
                Log.d("Hall", "entrou")
                for (objSnapshot in dataSnapshot.children) {
                    val e = objSnapshot.getValue(Hall::class.java)
                    if (e != null) {
                        e.trophy = e.trophy * -1
                        e.golden = e.golden * -1
                        e.silver = e.silver * -1
                        e.bronze = e.bronze * -1

                        Log.d("nome", ""+ e.nome)
                        Log.d("trofeus", ""+ e.trophy)
                        Log.d("ouro", ""+ e.golden)
                        Log.d("prata", ""+ e.silver)
                        Log.d("bronze", ""+ e.bronze)
                    }

                    databaseReference?.child("teste2")

                    if (e != null) {
                        listHall?.add(e)
                    }
                }

                    /*Esses for s'ao para ordenacao - testa se uma variavel do hall de alguem eh
                    igual a outro usuario, se for igual muda a ordem de todas as variaveis se o
                    segundo criterio for diferente */                for (interator1 in 0 until listHall!!.size) {
                    for (interator2 in interator1+1 until listHall!!.size) {
                        if(listHall?.get(interator1)?.trophy == listHall?.get(interator2)?.trophy){ // primeiro criterio
                            if(listHall?.get(interator1)?.golden!! < listHall?.get(interator2)?.golden!!){ /* segundo criterio, so mudar a variavel de criterio caso necesario*/
                                //variacel que guardara o objeto que sera mudado, um auxiliar na  troca de informacoes
                                var tempnome = listHall!!.get(interator1).nome
                                var temptrophy = listHall!!.get(interator1).trophy
                                var tempgolden = listHall!!.get(interator1).golden
                                var tempsilver = listHall!!.get(interator1).silver
                                var tempbronze = listHall!!.get(interator1).bronze
                                listHall!!.get(interator1).nome = listHall!!.get(interator2).nome
                                listHall!!.get(interator1).trophy = listHall!!.get(interator2).trophy
                                listHall!!.get(interator1).golden = listHall!!.get(interator2).golden
                                listHall!!.get(interator1).silver = listHall!!.get(interator2).silver
                                listHall!!.get(interator1).bronze = listHall!!.get(interator2).bronze
                                listHall!!.get(interator2).nome = tempnome
                                listHall!!.get(interator2).trophy = temptrophy
                                listHall!!.get(interator2).golden = tempgolden
                                listHall!!.get(interator2).silver = tempsilver
                                listHall!!.get(interator2).bronze = tempbronze
                            }
                            if(listHall?.get(interator1)?.golden == listHall?.get(interator2)?.golden){ // primeiro criterio
                                if(listHall?.get(interator1)?.silver!! < listHall?.get(interator2)?.silver!!){ /* segundo criterio, so mudar a variavel de criterio caso necesario*/
                                    //variacel que guardara o objeto que sera mudado, um auxiliar na  troca de informacoes
                                    var tempnome = listHall!!.get(interator1).nome
                                    var temptrophy = listHall!!.get(interator1).trophy
                                    var tempgolden = listHall!!.get(interator1).golden
                                    var tempsilver = listHall!!.get(interator1).silver
                                    var tempbronze = listHall!!.get(interator1).bronze
                                    listHall!!.get(interator1).nome = listHall!!.get(interator2).nome
                                    listHall!!.get(interator1).trophy = listHall!!.get(interator2).trophy
                                    listHall!!.get(interator1).golden = listHall!!.get(interator2).golden
                                    listHall!!.get(interator1).silver = listHall!!.get(interator2).silver
                                    listHall!!.get(interator1).bronze = listHall!!.get(interator2).bronze
                                    listHall!!.get(interator2).nome = tempnome
                                    listHall!!.get(interator2).trophy = temptrophy
                                    listHall!!.get(interator2).golden = tempgolden
                                    listHall!!.get(interator2).silver = tempsilver
                                    listHall!!.get(interator2).bronze = tempbronze
                                }

                                if(listHall?.get(interator1)?.silver == listHall?.get(interator2)?.silver){ // primeiro criterio
                                    if(listHall?.get(interator1)?.bronze!! < listHall?.get(interator2)?.bronze!!){ /* segundo criterio*/
                                        //variacel que guardara o objeto que sera mudado, um auxiliar na  troca de informacoes
                                        var tempnome = listHall!!.get(interator1).nome
                                        var temptrophy = listHall!!.get(interator1).trophy
                                        var tempgolden = listHall!!.get(interator1).golden
                                        var tempsilver = listHall!!.get(interator1).silver
                                        var tempbronze = listHall!!.get(interator1).bronze
                                        listHall!!.get(interator1).nome = listHall!!.get(interator2).nome
                                        listHall!!.get(interator1).trophy = listHall!!.get(interator2).trophy
                                        listHall!!.get(interator1).golden = listHall!!.get(interator2).golden
                                        listHall!!.get(interator1).silver = listHall!!.get(interator2).silver
                                        listHall!!.get(interator1).bronze = listHall!!.get(interator2).bronze
                                        listHall!!.get(interator2).nome = tempnome
                                        listHall!!.get(interator2).trophy = temptrophy
                                        listHall!!.get(interator2).golden = tempgolden
                                        listHall!!.get(interator2).silver = tempsilver
                                        listHall!!.get(interator2).bronze = tempbronze
                                    }
                                }
                            }
                        }
                    }
                }

                //TODO verificar como adicionar terceiro e quarto criterios - saldo e saldo de capotes

                arrayAdapterHall?.notifyDataSetChanged()
                Log.d("Ciclo", "aqiu passou")
            }

            override fun onCancelled(databaseError: DatabaseError) {

            }
        }

        //databaseReference.child("eventos").child(identificadorUsuarioLogado).addValueEventListener(valueEventListenerEventos);

    }

    override fun onStart() {
        super.onStart()
        databaseReference?.orderByChild("trophy")?.addValueEventListener(valueEventListenerHall)
        Log.i("Ciclo", "onStart")
    }

    override fun onStop() {
        super.onStop()
        databaseReference?.removeEventListener(valueEventListenerHall)
        Log.i("Ciclo", "onStop")
    }


}