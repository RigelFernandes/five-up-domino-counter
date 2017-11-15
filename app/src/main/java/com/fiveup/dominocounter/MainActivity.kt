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

        val mTextView: TextView = findViewById(R.id.counterUs)
        val usPlusButton: Button = findViewById(R.id.plusTeamUs)
        val usMinusButton: Button = findViewById(R.id.minusTeamUs)
        var b = 0

        usPlusButton.setOnClickListener({
            b = b+1
            Toast.makeText(this,"$b",Toast.LENGTH_LONG).show()
            mTextView.setText("$b")
        })

        usMinusButton.setOnClickListener({
            b = b-1
            Toast.makeText(this,"$b",Toast.LENGTH_LONG).show()
            mTextView.setText("$b")
        })
    }
}
