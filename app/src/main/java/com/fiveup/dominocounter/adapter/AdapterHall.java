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
import com.fiveup.dominocounter.model.Hall;

import java.util.ArrayList;

/**
 * Created by goett on 22/11/17.
 */

public class AdapterHall extends ArrayAdapter<Hall> {
    private ArrayList<Hall> arrayHall;
    private Context context;

    public AdapterHall(Context c, ArrayList<Hall> objects) {
        super(c, 0, objects);
        this.arrayHall = objects;
        this.context = c;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        View view = null;
        // Verifica se a lista está vazia
        if( arrayHall != null ){
            // inicializar objeto para montagem da view
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(context.LAYOUT_INFLATER_SERVICE);

            // Monta view a partir do xml
            view = inflater.inflate(R.layout.lista_hall, parent, false);

            // recupera elemento para exibição
            TextView contador = view.findViewById(R.id.tv_contador);
            ImageView imageView = view.findViewById(R.id.imageOuro);
            ImageView imageView2 = view.findViewById(R.id.imagePrata) ;
            ImageView imageView3 = view.findViewById(R.id.imageBronze) ;
            TextView nome = view.findViewById(R.id.tv_nome_player);
            //TextView trophy = view.findViewById(R.id.tv_trophy);
            TextView golden = view.findViewById(R.id.tv_golden);
            TextView silver = view.findViewById(R.id.tv_silver);
            TextView bronze = view.findViewById(R.id.tv_bronze);

            Log.d("Teste do AdapterHall", String.valueOf(position));
            Hall hall = arrayHall.get( position );
            if (position == 0) {
                imageView.setVisibility(View.VISIBLE);
            }
            /* pensar se o segundo e terceiro lugar terão trofeus de prata e ouro
            if (position == 1) {
                imageView2.setVisibility(View.VISIBLE);
            }
            if (position == 2) {
                imageView3.setVisibility(View.VISIBLE);
            }
            */

            contador.setText(""+(position+1));

            nome.setText(""+hall.getNome());
            //trophy.setText("Troféus: "+hall.getTrophy());
            golden.setText("Ouro: "+ hall.getGolden());
            silver.setText("Prata: "+hall.getSilver());
            bronze.setText("Bronze: "+hall.getBronze());
        }

        return view;

    }
}