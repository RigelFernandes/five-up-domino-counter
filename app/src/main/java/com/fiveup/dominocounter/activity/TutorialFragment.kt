package com.fiveup.dominocounter.activity

import android.content.Context
import android.content.SharedPreferences
import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import com.fiveup.dominocounter.R
import com.hololo.tutorial.library.Step
import com.hololo.tutorial.library.TutorialActivity
import kotlinx.android.synthetic.main.activity_profile.*

class TutorialFragment : TutorialActivity() {

    val PREFS_FILENAME = "com.fiveup.dominocounter.prefs"
    var prefs: SharedPreferences? = null
    var page: Int? = null
    val TAG = "TutorialFragment"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        addFragment(Step.Builder().setTitle("Money")
                .setContent("Money Content")
                .setBackgroundColor(R.color.accent_material_light)
                .setDrawable(R.drawable.ic_person_black_24dp)
                .setSummary("Money summary")
                .build())

        addFragment(Step.Builder().setTitle("Music")
                .setContent("Music Content")
                .setBackgroundColor(R.color.primary_dark_material_dark)
                .setDrawable(R.drawable.ic_group_black_24dp)
                .setSummary("Music summary")
                .build())

        addFragment(Step.Builder().setTitle("Time")
                .setContent("Time Content")
                .setBackgroundColor(R.color.primary_dark_material_dark)
                .setDrawable(R.drawable.ic_person_black_24dp)
                .setSummary("Time summary")
                .build())
    }

    override fun onClick(v: View?) {
        super.onClick(v)
        if (v?.id == R.id.prev) {
            Toast.makeText(this,"Previous",Toast.LENGTH_LONG).show()
            Log.d(TAG,"Previous page $page")
            return
        }
        if (v?.id == R.id.next) {
            Toast.makeText(this,"Next",Toast.LENGTH_LONG).show()
            Log.d(TAG,"Next page $page")
            return
        }
        if (v?.id == R.id.prev) {
            Toast.makeText(this,"Cancelled",Toast.LENGTH_LONG).show()
            Log.d(TAG,"Cancelled page $page")
            return
        }
        if (v?.id == R.id.next) {
            Toast.makeText(this,"This is the end",Toast.LENGTH_LONG).show()
            //mostra que o usuario ja conhece o app
            /*val editor = prefs!!.edit()
            editor.putBoolean("tutorialStatus", true)
            editor.apply()*/
            Log.d(TAG,"Finish page $page")
            return
        }
    }

    override fun currentFragmentPosition(p0: Int) {
        //Log.d(TAG,"$p0")
        page = p0
        //Toast.makeText(this,"$page",Toast.LENGTH_LONG).show()
    }

    override fun finishTutorial() {
        super.finishTutorial()
        if (page != 0 && page != null) {
            prefs = this.getSharedPreferences(PREFS_FILENAME, Context.MODE_PRIVATE)
            val editor = prefs!!.edit()
            editor.putBoolean("tutorialStatus", true)
            editor.apply()
            Log.d(TAG,"Finally finish button")
        }
    }
}