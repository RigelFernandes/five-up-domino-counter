package com.fiveup.dominocounter.activity

import android.content.Context
import android.content.SharedPreferences
import android.graphics.Color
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

        addFragment(Step.Builder().setTitle("Account created!")
                .setContent("You have successfully created an Five-up account!")
                .setBackgroundColor(Color.parseColor("#3F51B5"))
                .setDrawable(R.drawable.ic_login)
                .setSummary("The data provided so far is your email and your name, you can upload your photo later!")
                .build())

        addFragment(Step.Builder().setTitle("Cloud")
                .setContent("Now you can save data of your in-person games in the cloud")
                .setBackgroundColor(Color.parseColor("#3F51B5"))
                .setDrawable(R.drawable.ic_cloudy)
                .setSummary("Every match created is saved in the cloud, including players data, points of the match, date, hour and time elapsed. You only need two more steps to save your first match!")
                .build())

        addFragment(Step.Builder().setTitle("Championship")
                .setContent("Just choose a great name and click next! Yeah! Your championship is created!")
                .setBackgroundColor(Color.parseColor("#3F51B5"))
                .setDrawable(R.drawable.ic_championship_tutorial)
                .setSummary("The date and hour is created automatically! Later you can edit your championiship and upload a photo!")
                .build())

        addFragment(Step.Builder().setTitle("Add your Friends")
                .setContent("Invite your friends")
                .setBackgroundColor(Color.parseColor("#3F51B5"))
                .setDrawable(R.drawable.ic_add_player)
                .setSummary("Your friends have to download the app and login with a Google Account to appear to you!")
                .build())

        addFragment(Step.Builder().setTitle("Create a new Match")
                .setContent("Choose the players of the two teams for the in-person match " +
                        "and create the match here in Five-up!!!")
                .setBackgroundColor(Color.parseColor("#3F51B5"))
                .setDrawable(R.drawable.ic_in_person_match)
                .setSummary("Your friends have to be invited to this championship!")
                .build())

        addFragment(Step.Builder().setTitle("Use the counter!")
                .setContent("Using the counter your friend can see the match in real time!")
                .setBackgroundColor(Color.parseColor("#3F51B5"))
                .setDrawable(R.drawable.ic_scoreboard)
                .setSummary("The team that achieves a multiplier of 5 (the sum of the " +
                        "two edges) gains one point! After 40 points you can end the match! The" +
                        "data is saved in the cloud and generate a monthly ranking!")
                .build())
    }

    override fun onClick(v: View?) {
        super.onClick(v)
        if (v?.id == R.id.prev) {
            //Toast.makeText(this,"Previous",Toast.LENGTH_LONG).show()
            Log.d(TAG,"Previous page $page")
            return
        }
        if (v?.id == R.id.next) {
            //Toast.makeText(this,"Next",Toast.LENGTH_LONG).show()
            Log.d(TAG,"Next page $page")
            return
        }
        if (v?.id == R.id.prev) {
            //Toast.makeText(this,"Cancelled",Toast.LENGTH_LONG).show()
            Log.d(TAG,"Cancelled page $page")
            return
        }
        if (v?.id == R.id.next) {
            //Toast.makeText(this,"This is the end",Toast.LENGTH_LONG).show()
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
            Toast.makeText(this,"This tutorial will not appear anymore!",Toast.LENGTH_LONG).show()
            Log.d(TAG,"Finally finish button")
        }
    }
}