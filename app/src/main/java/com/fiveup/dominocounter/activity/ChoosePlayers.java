package com.fiveup.dominocounter.activity;

import android.content.Intent;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;

import com.fiveup.dominocounter.R;
import com.fiveup.dominocounter.help.AutoResizeTextView;
import com.fiveup.dominocounter.model.Usuario;
import com.google.firebase.FirebaseApp;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by goett on 09/02/18.
 */

public class ChoosePlayers extends AppCompatActivity {
    private EditText editPalavra;
    private ListView listVPesquisa;
    private AutoResizeTextView text1;
    private AutoResizeTextView text2;
    private AutoResizeTextView text3;
    private AutoResizeTextView text4;

    private FirebaseDatabase firebaseDatabase;
    private DatabaseReference databaseReference;

    private List<Usuario> listPessoa = new ArrayList<Usuario>();
    private ArrayAdapter<Usuario> arrayAdapterPessoa;
    private ArrayAdapter<String> arrayAdapterString;
    private List<String> list = new ArrayList<String>();
    String usuarioSelecionado;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.add_jogadores);

        // Get the Intent that started this activity and extract the string
        /*Intent intent = getIntent();
        String key = intent.getStringExtra(new MainActivity().getEXTRA_MESSAGE());*/
        inicializarComponentes();
        inicializarFirebase();
        eventoEdit();

        text1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                text1.setText("");
            }
        });
        text2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                text2.setText("");
            }
        });
        text3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                text3.setText("");
            }
        });
        text4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                text4.setText("");
            }
        });

        if(text1.getText() != "" && text2.getText() != "" && text3.getText() != "" && text4.getText() != "")
        {
            Log.d("Teste","Deu certo mamada");
            Intent intent = new Intent(ChoosePlayers.this, ChamaPartida.class);
            startActivity(intent);

        }

        listVPesquisa.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                usuarioSelecionado = (String) adapterView.getItemAtPosition(i);

                if (usuarioSelecionado.equals(text1.getText()) ||
                        usuarioSelecionado.equals(text2.getText()) ||
                        usuarioSelecionado.equals(text3.getText()) ||
                        usuarioSelecionado.equals(text4.getText()) )
                    return;

                if (text1.getText().equals(""))
                {
                  text1.setText(usuarioSelecionado);
                  return;
                }
                if (text2.getText().equals(""))
                {
                    text2.setText(usuarioSelecionado);
                    return;
                }
                if (text3.getText().equals(""))
                {
                    text3.setText(usuarioSelecionado);
                    return;
                }
                if (text4.getText().equals(""))
                {
                    text4.setText(usuarioSelecionado);
                    return;
                }

                Log.d("TagNome",usuarioSelecionado);


            }
        });

    }

    private void eventoEdit() {
        editPalavra.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }


            @Override
            public void afterTextChanged(Editable editable) {
                String palavra = editPalavra.getText().toString().trim();
                pesquisarPalavra(palavra);
            }
        });
    }

    private void pesquisarPalavra(String palavra) {
        Query query;
        if (palavra.equals("")){
            query = databaseReference.child("usuarios").orderByChild("nome");
        }else{
            query = databaseReference.child("usuarios").orderByChild("nome").startAt(palavra).endAt(palavra+"uf8ff");
        }
        listPessoa.clear();
        list.clear();

        query.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                for (DataSnapshot objSnapshot:dataSnapshot.getChildren()) {
                    Usuario p = objSnapshot.getValue(Usuario.class);
                    listPessoa.add(p);
                    list.add(p.getEmail());
                }

                arrayAdapterString = new ArrayAdapter<String>(ChoosePlayers.this,android.R.layout.simple_list_item_1,list);
                listVPesquisa.setAdapter(arrayAdapterString);
            }

            @Override
            public void onCancelled(DatabaseError databaseError) {

            }
        });


    }

    private void inicializarFirebase() {
        FirebaseApp.initializeApp(ChoosePlayers.this);
        firebaseDatabase = FirebaseDatabase.getInstance();
        databaseReference = firebaseDatabase.getReference();
    }

    private void inicializarComponentes() {
        editPalavra = (EditText)findViewById(R.id.editPalavra);
        listVPesquisa = (ListView)findViewById(R.id.listVPesquisa);
        text1 = (AutoResizeTextView)findViewById(R.id.text1);
        text2 = (AutoResizeTextView)findViewById(R.id.text2);
        text3 = (AutoResizeTextView)findViewById(R.id.text3);
        text4 = (AutoResizeTextView)findViewById(R.id.text4);
    }

    @Override
    protected void onResume() {
        super.onResume();
        pesquisarPalavra("");
    }

}
