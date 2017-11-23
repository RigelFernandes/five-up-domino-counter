package com.fiveup.dominocounter.activity

/**
 * Created by rigel on 18/11/17.
 */

import android.support.v4.app.Fragment
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.fiveup.dominocounter.R

class Tab3Ranking : Fragment(){

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        val rootView = inflater.inflate(R.layout.tab3ranking, container, false)
        return rootView
    }
}