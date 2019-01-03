package com.fiveup.dominocounter.activity

import android.content.Intent
import android.os.Bundle
import android.support.design.widget.Snackbar
import android.support.v7.app.AppCompatActivity
import com.fiveup.dominocounter.R

import kotlinx.android.synthetic.main.activity_new_championship.*
import kotlinx.android.synthetic.main.content_new_championship.*

class NewChampionshipActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_new_championship)
        setSupportActionBar(toolbar)

        val ed_text = et_championship_name.text

        fab.setOnClickListener { view ->
            if (ed_text.isEmpty()) {
                Snackbar.make(view, "Insert a title for your new championship", Snackbar.LENGTH_LONG)
                        .setAction("Action", null).show()
            } else {
                val intent = Intent(this@NewChampionshipActivity, InviteActivity::class.java)
                startActivity(intent)
            }
        }
    }

}
