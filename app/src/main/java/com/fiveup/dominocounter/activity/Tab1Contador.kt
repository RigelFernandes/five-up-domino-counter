package com.fiveup.dominocounter.activity

import android.support.v4.app.Fragment
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.fiveup.dominocounter.R
import com.google.firebase.database.FirebaseDatabase
import kotlinx.android.synthetic.main.tab1contador.*

class Tab1Contador : Fragment(){

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        Log.d("Tab1", "Entrou tab 1")
        val rootView = inflater.inflate(R.layout.tab1contador, container, false)
            return rootView


    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
/*
        var a = 0
        var b = 0

        plusTeamThem.setOnClickListener({
            b = b + 1
            //Toast.makeText(this,"$b", Toast.LENGTH_LONG).show()
            counterThem.text = "$b"

            val tsLong = System.currentTimeMillis() / 1000
            val ts = tsLong.toString()

            val database = FirebaseDatabase.getInstance()
            val myRef = database.getReference("partidas")

            myRef.child("-KzRKANRRYhwCdaMjplI").child("eles").child("pontuacao1").setValue("$b")
        })

        minusTeamThem.setOnClickListener({
            b = b -1
            //Toast.makeText(this,"$b", Toast.LENGTH_LONG).show()
            counterThem.text = "$b"

            val tsLong = System.currentTimeMillis() / 1000
            val ts = tsLong.toString()

            val database = FirebaseDatabase.getInstance()
            val myRef = database.getReference("partidas")

            myRef.child("-KzRKANRRYhwCdaMjplI").child("eles").child("pontuacao2").setValue("$b")
        })

        plusTeamUs.setOnClickListener({
            a = a +1
            //Toast.makeText(this,"$a", Toast.LENGTH_LONG).show()
            counterUs.text = "$a"

            val tsLong = System.currentTimeMillis() / 1000
            val ts = tsLong.toString()

            val database = FirebaseDatabase.getInstance()
            val myRef = database.getReference("partidas")

            myRef.child("-KzRKANRRYhwCdaMjplI").child("nos").child("pontuacao").setValue("$a")
        })

        minusTeamUs.setOnClickListener({
            a = a - 1
            //Toast.makeText(this,"enviou os dados", Toast.LENGTH_LONG).show()
            counterUs.text = "$a"

            val tsLong = System.currentTimeMillis() / 1000
            val ts = tsLong.toString()

            val database = FirebaseDatabase.getInstance()
            val myRef = database.getReference("partidas")

            myRef.child("-KzRKANRRYhwCdaMjplI").child("nos").child("pontuacao").setValue("$a")
        })
*/
    }
}