package com.fiveup.dominocounter.adapter;

import android.content.Context;
import android.graphics.Color;
import android.os.SystemClock;
import android.support.v4.content.ContextCompat;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Chronometer;
import android.widget.ImageView;
import android.widget.TextView;

import com.fiveup.dominocounter.R;
import com.fiveup.dominocounter.model.Tab2;
import com.google.firebase.storage.StorageReference;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.concurrent.TimeUnit;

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
            TextView placar1 = view.findViewById(R.id.tv_placar1);
            TextView placar2 = view.findViewById(R.id.tv_placar2);
            TextView jog1 = view.findViewById(R.id.tv_jog1);
            TextView jog2 = view.findViewById(R.id.tv_jog2);
            TextView jog3 = view.findViewById(R.id.tv_jog3);
            TextView jog4 = view.findViewById(R.id.tv_jog4);
            TextView jog1medal = view.findViewById(R.id.tv_jog1medal);
            TextView jog2medal = view.findViewById(R.id.tv_jog2medal);
            TextView jog3medal = view.findViewById(R.id.tv_jog3medal);
            TextView jog4medal = view.findViewById(R.id.tv_jog4medal);
            TextView tv_datetime = view.findViewById(R.id.tv_datetime);
            Chronometer simpleChronometer = view.findViewById(R.id.tv_chronos);

            Tab2 tab2 = contatos.get( position );

            // recupera tempo da partida
            Long yourmillisecondsFinal = tab2.getTsfinal() * - 1;
            //String sdf = new String("yyyy-MM-dd HH:mm:ss");
            Date tsfinal = new Date(yourmillisecondsFinal);

            Long yourmillisecondsInicial = tab2.getTsinicial() * - 1;

            SimpleDateFormat sdf = new SimpleDateFormat("ddMMMyyyy HH:mm");

            Date tsinicial = new Date(yourmillisecondsInicial);

            String datetime = sdf.format(tsinicial).toUpperCase();

            //Log.d("data",(sdf.format(tsinicial)).toUpperCase());
            //Log.d("data",datetime);

            Long inicial = tsinicial.getTime();

            Long diffInMillisec = tsfinal.getTime() -tsinicial.getTime();
            Long diffInSec = TimeUnit.MILLISECONDS.toSeconds(diffInMillisec);
            //Log.d("Segundos", diffInSec.toString());
            Long seconds = diffInSec % 60;
            //Log.d("Segundos2", seconds.toString());
            diffInSec /= 60;
            Long minutes =diffInSec % 60;
            //Log.d("minutos", minutes.toString());
            diffInSec /= 60;
            Long hours = diffInSec % 24;
            String sHour, sMinute, sSecond = "";

            if (hours < 10)
                sHour = "0"+hours;
            else
                sHour = ""+hours;

            if (minutes < 10)
                sMinute = "0"+minutes;
            else
                sMinute = ""+minutes;

            if (seconds < 10)
                sSecond = "0"+seconds;
            else
                sSecond = ""+seconds;

            String tempo = sHour+":"+sMinute+":"+sSecond;
            String tempoMinSec = sMinute+":"+sSecond;

            if (tab2.getTsinicialelapsed() != null && tab2.getStatus().equalsIgnoreCase("Andamento")) {
                //simpleChronometer.setBase(SystemClock.elapsedRealtime());
                simpleChronometer.setBase(tab2.getTsinicialelapsed());
                //int color = ContextCompat.getColor(context, R.color.green);
                //simpleChronometer.setTextColor(Color.red(color));
                simpleChronometer.start();
                //cronometro.setText("andamento..."); //cronometro aqui
            }
            else {
                if (sHour.equalsIgnoreCase("00")) {
                    simpleChronometer.setText(tempoMinSec);
                } else {
                    simpleChronometer.setText(tempo);
                }
            }

            tv_datetime.setText(datetime);
            placar1.setText(""+tab2.getPlacar1());
            placar2.setText(""+tab2.getPlacar2());
            jog1.setText(""+tab2.getJogador1());
            jog2.setText(""+tab2.getJogador2());
            jog3.setText(""+tab2.getJogador3());
            jog4.setText(""+tab2.getJogador4());
            jog1medal.setText(tab2.getJog1gold()+" - "+tab2.getJog1silver()+" - "+tab2.getJog1bronze());
            jog2medal.setText(tab2.getJog2gold()+" - "+tab2.getJog2silver()+" - "+tab2.getJog2bronze());
            jog3medal.setText(tab2.getJog3gold()+" - "+tab2.getJog3silver()+" - "+tab2.getJog3bronze());
            jog4medal.setText(tab2.getJog4gold()+" - "+tab2.getJog4silver()+" - "+tab2.getJog4bronze());


            // Get a reference to the storage service, which is used to create references in your storage bucket
            //StorageReference storage = firebase.storage();

            // Create a storage reference from our storage service
            //var storageRef = storage.ref();

            // Create a reference with an initial file path and name
            //var storage = firebase.storage();

            //StorageReference pathReference = storageRef.child("usuarios/cmlnZWxmZXJuYW5kZXNAZ21haWwuY29t/ic_avatar.jpg");

            //ImageView image = (ImageView)findViewById(R.id.imageView);

            // Load the image using Glide
            //Glide.with(this /*context*/ )
            //        .using(new FirebaseImageLoader())
            //        .load(storageReference)
            //        .into(image );

        }

        return view;

    }
}