package com.fiveup.dominocounter.activity

import android.app.Activity
import android.content.Context
import android.os.Bundle
import android.support.v4.app.Fragment
import android.support.v7.widget.LinearLayoutManager
import android.view.ContextMenu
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

/**
 * A simple [Fragment] subclass.
 * Activities that contain this fragment must implement the
 * [AllMatchesFragment.OnFragmentInteractionListener] interface
 * to handle interaction events.
 * Use the [AllMatchesFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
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

    class MatchItemRow(val match: Tab2): Item<ViewHolder>() {
        override fun bind(viewHolder: ViewHolder, position: Int) {
            viewHolder.itemView.tv_placar1.text = match.placar1.toString()
            viewHolder.itemView.tv_placar2.text = match.placar2.toString()
            viewHolder.itemView.tv_jog1medal.text = match.jog1gold.toString()+" - "+match.jog1silver.toString()+" - "+match.jog1bronze
            viewHolder.itemView.tv_jog2medal.text = match.jog2gold.toString()+" - "+match.jog2silver.toString()+" - "+match.jog2bronze
            viewHolder.itemView.tv_jog3medal.text = match.jog3gold.toString()+" - "+match.jog3silver.toString()+" - "+match.jog3bronze
            viewHolder.itemView.tv_jog4medal.text = match.jog4gold.toString()+" - "+match.jog4silver.toString()+" - "+match.jog4bronze
            // username1 e avatar1
            val email1 = match.jogador1
            val uid1 = Base64Custom.codificarBase64(email1)

            val ref = FirebaseDatabase.getInstance().getReference("/usuarios/$uid1")
            ref.addListenerForSingleValueEvent(object: ValueEventListener {
                override fun onDataChange(p0: DataSnapshot) {
                    val user = p0.getValue(Usuario::class.java)
                    viewHolder.itemView.tv_jog1.text = user?.nome

                    val targetImageView = viewHolder.itemView.imageView
                    if (user?.avatar !=null) {
                        Picasso.get().load(user?.avatar).into(targetImageView)
                    } else {
                        viewHolder.itemView.imageView.setBackgroundResource(R.drawable.ic_avatar)
                    }
                    //TODO Picasso nao esta funcionando com o get na versao 2.5.2 e nao funciona com with ...
                }

                override fun onCancelled(p0: DatabaseError?) {

                }
            })
            //fim user1 e avatar1
        }

        override fun getLayout(): Int {
            return R.layout.lista_tab2
        }
    }

    val allMatchesMap = HashMap<String, Tab2>()

    private fun refreshRecyclerViewMatches() {
        adapter.clear()
        allMatchesMap.values.forEach() {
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
            }
            override fun onChildChanged(p0: DataSnapshot?, p1: String?) {
                val match = p0!!.getValue(Tab2::class.java) ?: return
                allMatchesMap[p0.key!!] = match
                refreshRecyclerViewMatches()
            }
            override fun onChildMoved(p0: DataSnapshot?, p1: String?) {

            }
            override fun onChildRemoved(p0: DataSnapshot?) {

            }
            override fun onCancelled(p0: DatabaseError?) {

            }
        })
    }

    val adapter = GroupAdapter<ViewHolder>()

}