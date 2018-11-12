package com.fiveup.dominocounter.adapter;

import android.content.Context;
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
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        View view = null;
        // Verifica se a lista está vazia
        if( contatos != null ){
            // inicializar objeto para montagem da view
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(context.LAYOUT_INFLATER_SERVICE);

            // Monta view a partir do xml
            view = inflater.inflate(R.layout.lista_tab2, parent, false);

            // recupera elemento para exibição TODO recuperar e setar os 4 jogadores
            TextView placar1 = (TextView) view.findViewById(R.id.tv_placar1);
            TextView placar2 = (TextView) view.findViewById(R.id.tv_placar2);
            TextView jog1 = (TextView) view.findViewById(R.id.tv_jog1);
            TextView jog2 = (TextView) view.findViewById(R.id.tv_jog2);
            TextView jog3 = (TextView) view.findViewById(R.id.tv_jog3);
            TextView jog4 = (TextView) view.findViewById(R.id.tv_jog4);
            TextView cronometro = view.findViewById(R.id.tv_cronometro);

            Tab2 tab2 = contatos.get( position );
            cronometro.setText("21:21");
            placar1.setText(""+tab2.getPlacar1());
            placar2.setText(""+tab2.getPlacar2());
            jog1.setText(""+tab2.getJogador1());
            jog2.setText(""+tab2.getJogador2());
            jog3.setText(""+tab2.getJogador3());
            jog4.setText(""+tab2.getJogador4());

        }

        return view;

    }
}