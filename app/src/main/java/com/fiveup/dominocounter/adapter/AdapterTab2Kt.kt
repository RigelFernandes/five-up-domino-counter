package com.fiveup.dominocounter.adapter

/**
 * Created by goett on 25/11/17.
 */
import android.app.Activity
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView
import com.fiveup.dominocounter.R
import com.fiveup.dominocounter.model.Partida


/**
 * Created by bett on 8/21/17.
 */
class AdapterTab2Kt(private var activity: Activity, private var items: ArrayList<Partida>): BaseAdapter() {
//    var items = ArrayList<UserDto>()
//    var activity: Activity? = null

//    init {
//        this.activity = activity
//        this.items = items
//    }

    private class ViewHolder(row: View?) {
        var txtPlacar1: TextView? = null
        var txtPlacar2: TextView? = null

        init {
            this.txtPlacar1 = row?.findViewById<TextView>(R.id.tv_placar1)
            this.txtPlacar2 = row?.findViewById<TextView>(R.id.tv_placar2)
        }
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view: View?
        val viewHolder: ViewHolder
        if (convertView == null) {
            val inflater = activity.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
            view = inflater.inflate(R.layout.lista_tab2, null)
            viewHolder = ViewHolder(view)
            view?.tag = viewHolder
        } else {
            view = convertView
            viewHolder = view.tag as ViewHolder
        }

        var partidas = items[position]
        viewHolder.txtPlacar1?.text = partidas.placar1.toString()
        viewHolder.txtPlacar2?.text = partidas.placar2.toString()

        return view as View
    }

    override fun getItem(i: Int): Partida {
        return items[i]
    }

    override fun getItemId(i: Int): Long {
        return i.toLong()
    }

    override fun getCount(): Int {
        return items.size
    }


}