package com.fiveup.dominocounter.adapter;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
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
            TextView contador = (TextView) view.findViewById(R.id.tv_contador);
            ImageView imageView = (ImageView) view.findViewById(R.id.imageOuro);
            ImageView imageView2 = (ImageView) view.findViewById(R.id.imagePrata) ;
            ImageView imageView3 = (ImageView) view.findViewById(R.id.imageBronze) ;
            TextView nome = (TextView) view.findViewById(R.id.tv_nome);
            TextView pontos = (TextView) view.findViewById(R.id.tv_pontos);
            TextView capote = (TextView) view.findViewById(R.id.tv_capote);
            TextView saldo = (TextView) view.findViewById(R.id.tv_saldo);
            TextView jogos = (TextView) view.findViewById(R.id.tv_jogos);
            Log.d("TesteAdapter", String.valueOf(position));
            Ranking ranking = contatos.get( position );
            if (position == 0) {
                imageView.setVisibility(View.VISIBLE);
            }
            if (position == 1) {
                imageView2.setVisibility(View.VISIBLE);
            }
            if (position == 2) {
                imageView3.setVisibility(View.VISIBLE);
            }

            contador.setText(""+(position+1));


            nome.setText(""+ranking.getNome());
            pontos.setText(""+ranking.getPontos());
            capote.setText(""+ranking.getCapotepro());
            saldo.setText(""+ranking.getPlacarpro());
            jogos.setText(""+ranking.getPartidaganha()+" ("+ranking.getPartidaganha()+"/"+ranking.getPartidaperdida()+")");
            //TODO manipular dados obtidos (partidas ganhas / total de partidas)... pode ser aqui ou em Tab3Ranking


        }

        return view;

    }
}

