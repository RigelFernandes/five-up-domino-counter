package com.fiveup.dominocounter

import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import kotlinx.android.synthetic.main.activity_main.*

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        var b = 0
        plusTeamUs.setOnClickListener({
            b = b+1
            Toast.makeText(this,"$b",Toast.LENGTH_LONG).show()
        })
    }
}
