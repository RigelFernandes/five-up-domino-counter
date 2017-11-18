package com.fiveup.dominocounter

import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
//import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.ValueEventListener



class MainActivity : AppCompatActivity() {

    //private val mAuth: FirebaseAuth? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        //mAuth = FirebaseAuth.getInstance();


        // Check if user is signed in (non-null) and update UI accordingly.
        //val currentUser = mAuth.currentUser
        //updateUI(currentUser)

        val usTextView: TextView = findViewById(R.id.counterUs)
        val themTextView: TextView = findViewById(R.id.counterThem)
        val usPlusButton: Button = findViewById(R.id.plusTeamUs)
        val usMinusButton: Button = findViewById(R.id.minusTeamUs)
        val themPlusButton: Button = findViewById(R.id.plusTeamThem)
        val themMinusButton: Button = findViewById(R.id.minusTeamThem)
        var a = 0
        var b = 0

        themPlusButton.setOnClickListener({
            b = b+1
            Toast.makeText(this,"$b",Toast.LENGTH_LONG).show()
            themTextView.setText("$b")

            val tsLong = System.currentTimeMillis() / 1000
            val ts = tsLong.toString()

            val database = FirebaseDatabase.getInstance()
            val myRef = database.getReference("them")

            myRef.setValue("timestamp $ts score $b")
        })

        themMinusButton.setOnClickListener({
            b = b-1
            Toast.makeText(this,"$b",Toast.LENGTH_LONG).show()
            themTextView.setText("$b")

            val tsLong = System.currentTimeMillis() / 1000
            val ts = tsLong.toString()

            val database = FirebaseDatabase.getInstance()
            val myRef = database.getReference("them")

            myRef.setValue("timestamp $ts score $b")
        })

        usPlusButton.setOnClickListener({
            a = a+1
            Toast.makeText(this,"$a",Toast.LENGTH_LONG).show()
            usTextView.setText("$a")

            val tsLong = System.currentTimeMillis() / 1000
            val ts = tsLong.toString()

            val database = FirebaseDatabase.getInstance()
            val myRef = database.getReference("us")

            myRef.setValue("timestamp $ts score $a")
        })

        usMinusButton.setOnClickListener({
            a = a-1
            Toast.makeText(this,"enviou os dados",Toast.LENGTH_LONG).show()
            usTextView.setText("$a")

            val tsLong = System.currentTimeMillis() / 1000
            val ts = tsLong.toString()

            val database = FirebaseDatabase.getInstance()
            val myRef = database.getReference("us")

            myRef.setValue("timestamp $ts score $a")
        })
    }
}
