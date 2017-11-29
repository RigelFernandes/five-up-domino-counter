package com.fiveup.dominocounter.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import com.fiveup.dominocounter.R;
import com.fiveup.dominocounter.model.Ranking;

import java.util.ArrayList;

/**
 * Created by goett on 22/11/17.
 */

public class AdapterRanking extends ArrayAdapter<Ranking> {
    private ArrayList<Ranking> contatos;
    private Context context;

    public AdapterRanking(Context c, ArrayList<Ranking> objects) {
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
            view = inflater.inflate(R.layout.lista_ranking, parent, false);

            // recupera elemento para exibição
            TextView nome = (TextView) view.findViewById(R.id.tv_nome);
            TextView pontos = (TextView) view.findViewById(R.id.tv_pontos);

            Ranking ranking = contatos.get( position );
            nome.setText(""+ranking.getNome());
            pontos.setText(""+ranking.getPontos() );

        }

        return view;

    }
}

