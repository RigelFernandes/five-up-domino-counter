package com.fiveup.dominocounter.activity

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

        rootView.recyclerview_all_matches.adapter = adapter

        rootView.recyclerview_all_matches.layoutManager = LinearLayoutManager(activity)

        fetchMatches()

        return rootView
    }

    class MatchItemRow(var match: Tab2): Item<ViewHolder>() {
        override fun bind(viewHolder: ViewHolder, position: Int) {
            viewHolder.itemView.tv_placar1.text = match.placar1.toString()
            viewHolder.itemView.tv_placar2.text = match.placar2.toString()

            val datetime = Date(match.tsinicial*-1)
            viewHolder.itemView.tv_datetime.text = SimpleDateFormat("ddMMMYYYY H:mm").format(datetime).toUpperCase()

            //cronometro
            val yourmillisecondsFinal = match.tsfinal!! * -1
            val tsfinal = Date(yourmillisecondsFinal!!)
            val yourmillisecondsInicial = match.tsinicial!! * -1
            val tsinicial = Date(yourmillisecondsInicial)

            val diffInMillisec = tsfinal.getTime() - tsinicial.getTime()
            var diffInSec: Long? = TimeUnit.MILLISECONDS.toSeconds(diffInMillisec!!)
            //Log.d("Segundos", diffInSec.toString());
            val seconds = diffInSec!! % 60
            //Log.d("Segundos2", seconds.toString());
            diffInSec /= 60
            val minutes = diffInSec % 60
            //Log.d("minutos", minutes.toString());
            diffInSec /= 60
            val hours = diffInSec % 24
            val sHour: String
            val sMinute: String
            var sSecond = ""

            if (hours < 10)
                sHour = "0$hours"
            else
                sHour = "" + hours

            if (minutes < 10)
                sMinute = "0$minutes"
            else
                sMinute = "" + minutes

            if (seconds < 10)
                sSecond = "0$seconds"
            else
                sSecond = "" + seconds

            val tempo = "$sHour:$sMinute:$sSecond"
            val tempoMinSec = "$sMinute:$sSecond"

            if (match.tsinicialelapsed != null && match.status.equals("Andamento", ignoreCase = true)) run {
                val lastSuccess = yourmillisecondsInicial
                val elapsedRealtimeOffset = System.currentTimeMillis() - SystemClock.elapsedRealtime()
                viewHolder.itemView.tv_chronos.base = lastSuccess - elapsedRealtimeOffset
                viewHolder.itemView.tv_chronos.start()
            } else run {
                if (sHour.equals("00", ignoreCase = true)) {
                    viewHolder.itemView.tv_chronos.setText(tempoMinSec)
                } else {
                    viewHolder.itemView.tv_chronos.setText(tempo)
                }
            }



            viewHolder.itemView.tv_jog1medal.text = match.jog1gold?.toString()+" - "+match.jog1silver?.toString()+" - "+match.jog1bronze?.toString()
            viewHolder.itemView.tv_jog2medal.text = match.jog2gold?.toString()+" - "+match.jog2silver?.toString()+" - "+match.jog2bronze?.toString()
            viewHolder.itemView.tv_jog3medal.text = match.jog3gold?.toString()+" - "+match.jog3silver?.toString()+" - "+match.jog3bronze?.toString()
            viewHolder.itemView.tv_jog4medal.text = match.jog4gold?.toString()+" - "+match.jog4silver?.toString()+" - "+match.jog4bronze?.toString()

            // username1 e avatar1
            val email1 = match.jogador1
            val uid1 = Base64Custom.codificarBase64(email1)

            val ref = FirebaseDatabase.getInstance().getReference("/usuarios")
            ref.child("/$uid1").addListenerForSingleValueEvent(object: ValueEventListener {
                override fun onDataChange(p0: DataSnapshot) {
                    val user = p0.getValue(Usuario::class.java)
                    viewHolder.itemView.tv_jog1.text = user?.nome

                    val targetImageView = viewHolder.itemView.imageViewjog1
                    viewHolder.itemView.imageViewjog1.setBackgroundResource(R.drawable.ic_avatar)

                    if (user?.avatar !=null)
                        Picasso.get().load(user.avatar).into(targetImageView)

                    //TODO imagens estao sendo mostradas em usuarios diferentes...
                    //TODO trava quando nova partida é inserida
                }

                override fun onCancelled(p0: DatabaseError?) {
                    Log.d("AllMatchesFragment",p0.toString())

                }
            })
            //fim user1 e avatar1

            // username2 e avatar2
            val email2 = match.jogador2
            val uid2 = Base64Custom.codificarBase64(email2)

            ref.child("/$uid2").addListenerForSingleValueEvent(object: ValueEventListener {
                override fun onDataChange(p0: DataSnapshot) {
                    val user = p0.getValue(Usuario::class.java)
                    viewHolder.itemView.tv_jog2.text = user?.nome

                    val targetImageView = viewHolder.itemView.imageViewjog2
                    viewHolder.itemView.imageViewjog2.setBackgroundResource(R.drawable.ic_avatar)

                    if (user?.avatar !=null)
                        Picasso.get().load(user.avatar).into(targetImageView)

                    //TODO imagens estao sendo mostradas em usuarios diferentes...
                    //TODO trava quando nova partida é inserida
                }

                override fun onCancelled(p0: DatabaseError?) {
                    Log.d("AllMatchesFragment",p0.toString())

                }
            })
            //fim user2 e avatar2

            // username3 e avatar3
            val email3 = match.jogador3
            val uid3 = Base64Custom.codificarBase64(email3)

            ref.child("/$uid3").addListenerForSingleValueEvent(object: ValueEventListener {
                override fun onDataChange(p0: DataSnapshot) {
                    val user = p0.getValue(Usuario::class.java)
                    viewHolder.itemView.tv_jog3.text = user?.nome

                    val targetImageView = viewHolder.itemView.imageViewjog3
                    viewHolder.itemView.imageViewjog3.setBackgroundResource(R.drawable.ic_avatar)

                    if (user?.avatar !=null)
                        Picasso.get().load(user.avatar).into(targetImageView)

                    //TODO imagens estao sendo mostradas em usuarios diferentes...
                    //TODO trava quando nova partida é inserida
                }

                override fun onCancelled(p0: DatabaseError?) {
                    Log.d("AllMatchesFragment",p0.toString())

                }
            })
            //fim user3 e avatar3

            // username4 e avatar4
            val email4 = match.jogador4
            val uid4 = Base64Custom.codificarBase64(email4)

            ref.child("/$uid4").addListenerForSingleValueEvent(object: ValueEventListener {
                override fun onDataChange(p0: DataSnapshot) {
                    val user = p0.getValue(Usuario::class.java)
                    viewHolder.itemView.tv_jog4.text = user?.nome

                    val targetImageView = viewHolder.itemView.imageViewjog4
                    viewHolder.itemView.imageViewjog4.setBackgroundResource(R.drawable.ic_avatar)

                    if (user?.avatar !=null)
                        Picasso.get().load(user.avatar).into(targetImageView)

                    //TODO imagens estao sendo mostradas em usuarios diferentes...
                    //TODO trava quando nova partida é inserida
                }

                override fun onCancelled(p0: DatabaseError?) {
                    Log.d("AllMatchesFragment",p0.toString())

                }
            })
            //fim user4 e avatar4
        }

        override fun getLayout(): Int {
            return R.layout.lista_tab2
        }
    }

    val allMatchesMap = HashMap<String, Tab2>()

    private fun refreshRecyclerViewMatches() {
        adapter.clear()
        //sort
        val sortedMap = allMatchesMap.toSortedMap(compareBy {allMatchesMap[it]!!.tsinicial})
        sortedMap.values.forEach() {
            adapter.add(MatchItemRow(it))
        }
    }

    private fun fetchMatches() {
        val ref = FirebaseDatabase.getInstance().getReference("/partidas").orderByChild("tsinicial")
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
                //val match = p0!!.getValue(Tab2::class.java) ?: return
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

    val adapter = GroupAdapter<ViewHolder>()

}