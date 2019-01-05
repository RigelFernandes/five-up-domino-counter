package com.fiveup.dominocounter.view

import android.util.Log
import android.view.View
import android.widget.ImageView
import android.widget.Toast
import com.fiveup.dominocounter.R
import com.fiveup.dominocounter.model.Usuario
import com.google.firebase.database.DataSnapshot
import com.squareup.picasso.Picasso
import com.xwray.groupie.Item
import com.xwray.groupie.ViewHolder
import kotlinx.android.synthetic.main.lista_invite.view.*

/**
 * Created by rigel on 02/01/19.
 */
//class InviteRow(val mapData:Map<String,Usuario>): Item<ViewHolder>() {
class InviteRow(val user:Usuario): Item<ViewHolder>() {
    val TAG = "InviteRow"
    override fun bind(viewHolder: ViewHolder, position: Int) {
        Log.d(TAG,"chegou bind")

        //mapData.values

        viewHolder.itemView.tv_nome_player.text = user.nome
        viewHolder.itemView.tv_email_player.text = user.email

        val targetImageView = viewHolder.itemView.img_avatar_player
        Picasso.get().load(user.avatar).into(targetImageView)

        if(user.avatar == null) {
            viewHolder.itemView.img_avatar_player.setBackgroundResource(R.drawable.ic_avatar)
        }

        val iconAdd = viewHolder.itemView.img_add_player
        iconAdd.setOnClickListener(View.OnClickListener {
            //viewHolder.itemView.tv_nome_player.text = user.email
            //TODO insert the championship key in user node and add this user to the usuarios node of the new championship
            Log.d(TAG,"add_player icon works")
        })
    }

    override fun getLayout(): Int {
        Log.d(TAG,"chegou getLayout")
        return R.layout.lista_invite
    }

}