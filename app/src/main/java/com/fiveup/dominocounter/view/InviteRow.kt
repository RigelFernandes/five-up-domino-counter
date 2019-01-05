package com.fiveup.dominocounter.view

import android.app.Activity
import android.content.Context
import android.content.SharedPreferences
import android.support.design.widget.CoordinatorLayout
import android.support.design.widget.Snackbar
import android.util.Log
import android.view.View
import android.widget.ImageView
import android.widget.Toast
import com.fiveup.dominocounter.R
import com.fiveup.dominocounter.help.Base64Custom
import com.fiveup.dominocounter.model.Usuario
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.FirebaseDatabase
import com.squareup.picasso.Picasso
import com.xwray.groupie.Item
import com.xwray.groupie.ViewHolder
import kotlinx.android.synthetic.main.lista_invite.view.*

/**
 * Created by rigel on 02/01/19.
 */
//class InviteRow(val mapData:Map<String,Usuario>): Item<ViewHolder>() {
class InviteRow(val ctx: Context,val user:Usuario): Item<ViewHolder>() {
    val TAG = "InviteRow"
    val PREFS_FILENAME = "com.fiveup.dominocounter.prefs"
    var prefs: SharedPreferences? = null

    override fun bind(viewHolder: ViewHolder, position: Int) {
        Log.d(TAG,"chegou bind")

        prefs = ctx.getSharedPreferences(PREFS_FILENAME, Context.MODE_PRIVATE)

        val keyChampionship = prefs!!.getString("keyChampionship","DEFAULT")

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

            val ref = FirebaseDatabase.getInstance().getReference("championship")

            val name = user.nome
            val email = user.email
            val uid = Base64Custom.codificarBase64(user.email)

            Log.d(TAG,name+" "+email+" "+uid)

            // usuario
            data class Usuario(
                    val nome: String,
                    val email: String
            )
            ref.child("$keyChampionship").child("usuarios").child(uid).setValue(Usuario(name!!,email!!))

            val reff = FirebaseDatabase.getInstance().getReference("usuarios")

            reff.child(uid).child("championship").child("$keyChampionship").setValue(true)
                    .addOnSuccessListener {
                        Snackbar.make(targetImageView, "Player added successfully to your championship!", Snackbar.LENGTH_LONG)
                                .setAction("Action", null).show()
                    }


            //TODO insert the championship key in user node and add this user to the usuarios node of the new championship

            Log.d(TAG,"add_player icon works")
        })
    }

    override fun getLayout(): Int {
        Log.d(TAG,"chegou getLayout")
        return R.layout.lista_invite
    }
}