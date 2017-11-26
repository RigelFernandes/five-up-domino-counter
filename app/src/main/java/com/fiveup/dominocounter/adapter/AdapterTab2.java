package com.fiveup.dominocounter.adapter;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import com.fiveup.dominocounter.R;
import com.fiveup.dominocounter.model.Tab2;

import java.util.ArrayList;

/**
 * Created by goett on 22/11/17.
 */

public class AdapterTab2 extends ArrayAdapter<Tab2> {
    private ArrayList<Tab2> contatos;
    private Context context;

    public AdapterTab2(Context c, ArrayList<Tab2> objects) {
        super(c, 0, objects);
        this.contatos = objects;
        this.context = c;
        Log.d("Adapter", "Entrou adapter1");
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        View view = null;
        Log.d("Adapter", "Entrou adapter vazio");
        // Verifica se a lista está vazia
        if( contatos != null ){
            Log.d("Adapter", "Entrou adapter getview");
            // inicializar objeto para montagem da view
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(context.LAYOUT_INFLATER_SERVICE);

            // Monta view a partir do xml
            view = inflater.inflate(R.layout.lista_tab2, parent, false);

            // recupera elemento para exibição
            TextView nomeEvento = (TextView) view.findViewById(R.id.tv_placar1);
            TextView localEvento = (TextView) view.findViewById(R.id.tv_placar2);

            Tab2 tab2 = contatos.get( position );
            nomeEvento.setText(""+tab2.getPlacar1());
            localEvento.setText(""+tab2.getPlacar2() );

        }

        return view;

    }
}

