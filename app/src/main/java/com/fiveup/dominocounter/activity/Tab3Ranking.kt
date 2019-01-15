package com.fiveup.dominocounter.activity

/**
 * Created by rigel on 18/11/17.
 */

import android.content.Context
import android.content.SharedPreferences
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
    val PREFS_FILENAME = "com.fiveup.dominocounter.prefs"
    var prefs: SharedPreferences? = null


    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        val rootView = inflater.inflate(R.layout.tab3ranking, container, false)

        prefs = activity?.getSharedPreferences(PREFS_FILENAME, Context.MODE_PRIVATE)
        val keyChampionship = prefs!!.getString("keyChampionship","DEFAULT")

        listV_ranking = rootView?.findViewById<ListView>(R.id.listV_ranking)

        listRanking = ArrayList<Ranking>()

        arrayAdapterRanking = AdapterRanking(activity, listRanking)

        listV_ranking?.adapter = arrayAdapterRanking;

        Log.d("Tab3", "Entrou tab 3")

        databaseReference = ConfiguracaoFirebase.getFirebase()
                .child("championship").child("$keyChampionship").child("ranking")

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
                        if (e.pontos.equals(0)) {

                        } else {
                            e.pontos = e.pontos * -1
                        }


                        e.capotepro = e.capotepro * -1
                        e.partidaganha = e.partidaganha * -1
                        e.placarpro = e.placarpro * -1

                        /*Log.d("Nome", ""+ e.nome)
                        Log.d("Pontos", ""+ e.pontos)
                        Log.d("Partidas Ganhas", ""+ e.partidaganha)
                        Log.d("Partidas Perdidas", ""+ e.partidaperdida)*/

                        var a = e.partidaganha
                        var b = e.partidaperdida
                        var c = a + b
                        var aproveitamento = a/c.toDouble()

                        if (e.partidaganha != 0 || e.partidaperdida != 0) {
                            e.accu = aproveitamento
                        } else {
                            e.accu = 0.0
                        }

                        e.saldo = e.placarpro - e.placarcontra

                        e.saldoCapote = e.capotepro - e.capotecontra

                        Log.d("nome", ""+ e.nome)
                        Log.d("saldoCapote", ""+ e.saldoCapote)
                        /*Log.d("Aproveitamento", ""+ e.accu)
                        Log.d("Saldo", ""+ e.saldo)*/

                    }

                    databaseReference?.child("teste2")
                    Log.d("ValorRanking", ""+ e?.pontos)
                    //         Log.d("PLacar", e?.placar2)
                    if (e != null) {
                        listRanking?.add(e)
                    }
                }

                    /*Esses for s'ao para ordenacao - testa se uma variavel do ranking de alguem eh
                    igual a outro usuario, se for igual muda a ordem de todas as variaveis se o
                    segundo criterio for diferente */                for (interator1 in 0 until listRanking!!.size) {
                    for (interator2 in interator1+1 until listRanking!!.size) {
                        if(listRanking?.get(interator1)?.pontos == listRanking?.get(interator2)?.pontos){ // primeiro criterio
                            if(listRanking?.get(interator1)?.accu!! < listRanking?.get(interator2)?.accu!!){ /* segundo criterio, so mudar a variavel de criterio caso necesario*/
                                //variacel que guardara o objeto que sera mudado, um auxiliar na  troca de informacoes
                                var tempnome = listRanking!!.get(interator1).nome
                                var temppontos = listRanking!!.get(interator1).pontos
                                var tempacuu = listRanking!!.get(interator1).accu
                                var tempsaldo = listRanking!!.get(interator1).saldo
                                var tempcapote = listRanking!!.get(interator1).capotepro
                                var tempcapoteSofrido = listRanking!!.get(interator1).capotecontra
                                var temppartidaganha = listRanking!!.get(interator1).partidaganha
                                var temppartidaperdida = listRanking!!.get(interator1).partidaperdida
                                listRanking!!.get(interator1).nome = listRanking!!.get(interator2).nome
                                listRanking!!.get(interator1).pontos = listRanking!!.get(interator2).pontos
                                listRanking!!.get(interator1).accu = listRanking!!.get(interator2).accu
                                listRanking!!.get(interator1).saldo = listRanking!!.get(interator2).saldo
                                listRanking!!.get(interator1).capotepro = listRanking!!.get(interator2).capotepro
                                listRanking!!.get(interator1).capotecontra = listRanking!!.get(interator2).capotecontra
                                listRanking!!.get(interator1).partidaganha = listRanking!!.get(interator2).partidaganha
                                listRanking!!.get(interator1).partidaperdida = listRanking!!.get(interator2).partidaperdida
                                listRanking!!.get(interator2).nome = tempnome
                                listRanking!!.get(interator2).pontos = temppontos
                                listRanking!!.get(interator2).accu = tempacuu
                                listRanking!!.get(interator2).saldo = tempsaldo
                                listRanking!!.get(interator2).capotepro = tempcapote
                                listRanking!!.get(interator2).capotecontra = tempcapoteSofrido
                                listRanking!!.get(interator2).partidaganha = temppartidaganha
                                listRanking!!.get(interator2).partidaperdida = temppartidaperdida
                            }
                            if(listRanking?.get(interator1)?.accu == listRanking?.get(interator2)?.accu){ // primeiro criterio
                                if(listRanking?.get(interator1)?.saldo!! < listRanking?.get(interator2)?.saldo!!){ /* segundo criterio, so mudar a variavel de criterio caso necesario*/
                                    //variacel que guardara o objeto que sera mudado, um auxiliar na  troca de informacoes
                                    var tempnome = listRanking!!.get(interator1).nome
                                    var temppontos = listRanking!!.get(interator1).pontos
                                    var tempacuu = listRanking!!.get(interator1).accu
                                    var tempsaldo = listRanking!!.get(interator1).saldo
                                    var tempcapote = listRanking!!.get(interator1).capotepro
                                    var tempcapoteSofrido = listRanking!!.get(interator1).capotecontra
                                    var temppartidaganha = listRanking!!.get(interator1).partidaganha
                                    var temppartidaperdida = listRanking!!.get(interator1).partidaperdida
                                    listRanking!!.get(interator1).nome = listRanking!!.get(interator2).nome
                                    listRanking!!.get(interator1).pontos = listRanking!!.get(interator2).pontos
                                    listRanking!!.get(interator1).accu = listRanking!!.get(interator2).accu
                                    listRanking!!.get(interator1).saldo = listRanking!!.get(interator2).saldo
                                    listRanking!!.get(interator1).capotepro = listRanking!!.get(interator2).capotepro
                                    listRanking!!.get(interator1).capotecontra = listRanking!!.get(interator2).capotecontra
                                    listRanking!!.get(interator1).partidaganha = listRanking!!.get(interator2).partidaganha
                                    listRanking!!.get(interator1).partidaperdida = listRanking!!.get(interator2).partidaperdida
                                    listRanking!!.get(interator2).nome = tempnome
                                    listRanking!!.get(interator2).pontos = temppontos
                                    listRanking!!.get(interator2).accu = tempacuu
                                    listRanking!!.get(interator2).saldo = tempsaldo
                                    listRanking!!.get(interator2).capotepro = tempcapote
                                    listRanking!!.get(interator2).capotecontra = tempcapoteSofrido
                                    listRanking!!.get(interator2).partidaganha = temppartidaganha
                                    listRanking!!.get(interator2).partidaperdida = temppartidaperdida
                                }

                                if(listRanking?.get(interator1)?.saldo == listRanking?.get(interator2)?.saldo){ // primeiro criterio
                                    if(listRanking?.get(interator1)?.saldoCapote!! < listRanking?.get(interator2)?.saldoCapote!!){ /* segundo criterio*/
                                        //variacel que guardara o objeto que sera mudado, um auxiliar na  troca de informacoes
                                        var tempnome = listRanking!!.get(interator1).nome
                                        var temppontos = listRanking!!.get(interator1).pontos
                                        var tempacuu = listRanking!!.get(interator1).accu
                                        var tempsaldo = listRanking!!.get(interator1).saldo
                                        var tempcapote = listRanking!!.get(interator1).capotepro
                                        var tempcapoteSofrido = listRanking!!.get(interator1).capotecontra
                                        var temppartidaganha = listRanking!!.get(interator1).partidaganha
                                        var temppartidaperdida = listRanking!!.get(interator1).partidaperdida
                                        listRanking!!.get(interator1).nome = listRanking!!.get(interator2).nome
                                        listRanking!!.get(interator1).pontos = listRanking!!.get(interator2).pontos
                                        listRanking!!.get(interator1).accu = listRanking!!.get(interator2).accu
                                        listRanking!!.get(interator1).saldo = listRanking!!.get(interator2).saldo
                                        listRanking!!.get(interator1).capotepro = listRanking!!.get(interator2).capotepro
                                        listRanking!!.get(interator1).capotecontra = listRanking!!.get(interator2).capotecontra
                                        listRanking!!.get(interator1).partidaganha = listRanking!!.get(interator2).partidaganha
                                        listRanking!!.get(interator1).partidaperdida = listRanking!!.get(interator2).partidaperdida
                                        listRanking!!.get(interator2).nome = tempnome
                                        listRanking!!.get(interator2).pontos = temppontos
                                        listRanking!!.get(interator2).accu = tempacuu
                                        listRanking!!.get(interator2).saldo = tempsaldo
                                        listRanking!!.get(interator2).capotepro = tempcapote
                                        listRanking!!.get(interator2).capotecontra = tempcapoteSofrido
                                        listRanking!!.get(interator2).partidaganha = temppartidaganha
                                        listRanking!!.get(interator2).partidaperdida = temppartidaperdida
                                    }
                                }
                            }
                        }
                    }
                }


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