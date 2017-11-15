package com.fiveup.dominocounter

import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import kotlinx.android.synthetic.main.activity_main.*

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val usTextView: TextView = findViewById(R.id.counterUs)
        val themTextView: TextView = findViewById(R.id.counterThem)
        val usPlusButton: Button = findViewById(R.id.plusTeamUs)
        val usMinusButton: Button = findViewById(R.id.minusTeamUs)
        val themPlusButton: Button = findViewById(R.id.plusTeamThem)
        val themMinusButton: Button = findViewById(R.id.minusTeamThem)
        var a = 0
        var b = 0

        usPlusButton.setOnClickListener({
            a = a+1
            Toast.makeText(this,"$a",Toast.LENGTH_LONG).show()
            usTextView.setText("$a")
        })

        usMinusButton.setOnClickListener({
            a = a-1
            Toast.makeText(this,"$a",Toast.LENGTH_LONG).show()
            usTextView.setText("$a")
        })

        themPlusButton.setOnClickListener({
            b = b+1
            Toast.makeText(this,"$b",Toast.LENGTH_LONG).show()
            themTextView.setText("$b")
        })

        themMinusButton.setOnClickListener({
            b = b-1
            Toast.makeText(this,"$b",Toast.LENGTH_LONG).show()
            themTextView.setText("$b")
        })
    }
}
