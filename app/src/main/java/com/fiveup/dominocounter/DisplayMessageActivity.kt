package com.fiveup.dominocounter

import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import com.google.firebase.database.FirebaseDatabase
import kotlinx.android.synthetic.main.tab1contador.*
import com.fiveup.dominocounter.activity.MainActivity
import android.content.Intent
import com.google.firebase.database.DataSnapshot
import kotlinx.android.synthetic.main.activity_display_message.*
import kotlinx.android.synthetic.main.tab2partidas.*

class DisplayMessageActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_display_message)

        // Get the Intent that started this activity and extract the string
        val intent = getIntent()
        val key = intent.getStringExtra(MainActivity().EXTRA_MESSAGE)
        //val key = "com.fiveup.dominocounter.activity.MESSAGE"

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

            myRef.child("$key").child("placar1").setValue("$b")
        })

        minusTeamThem.setOnClickListener({
            b = b -1
            //Toast.makeText(this,"$b", Toast.LENGTH_LONG).show()
            counterThem.text = "$b"

            val tsLong = System.currentTimeMillis() / 1000
            val ts = tsLong.toString()

            val database = FirebaseDatabase.getInstance()
            val myRef = database.getReference("partidas")

            myRef.child("$key").child("placar1").setValue("$b")
        })

        plusTeamUs.setOnClickListener({
            a = a +1
            //Toast.makeText(this,"$a", Toast.LENGTH_LONG).show()
            counterUs.text = "$a"

            val tsLong = System.currentTimeMillis() / 1000
            val ts = tsLong.toString()

            val database = FirebaseDatabase.getInstance()
            val myRef = database.getReference("partidas")

            myRef.child("$key").child("placar2").setValue("$a")
        })

        minusTeamUs.setOnClickListener({
            a = a - 1
            //Toast.makeText(this,"enviou os dados", Toast.LENGTH_LONG).show()
            counterUs.text = "$a"

            val tsLong = System.currentTimeMillis() / 1000
            val ts = tsLong.toString()

            val database = FirebaseDatabase.getInstance()
            val myRef = database.getReference("partidas")

            myRef.child("$key").child("placar2").setValue("$a")
        })
    }
}
