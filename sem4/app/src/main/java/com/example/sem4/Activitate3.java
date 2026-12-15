package com.example.sem4;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class Activitate3 extends AppCompatActivity {

   private List<Mancare> lista = null;
    private int idModificat=0;
    private MancareAdapter adapter=null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_activitate3);

        lista = (List<Mancare>) getIntent().getSerializableExtra("lista");

        List<Mancare> dinDB = MancareDatabase.getInstance(this).mancareDao().getAll();
//        lista.addAll(dinDB);

        for (Mancare m : dinDB) {
            boolean exista = false;
            for (Mancare x : lista) {
                if (x.getDenumire().equals(m.getDenumire())) {
                    exista = true;
                }
            }
            if (!exista) {
                lista.add(m);
            }
        }

//        ArrayAdapter<Mancare> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, lista);
        ListView lv = findViewById(R.id.lvMancaruri);
//        lv.setAdapter(adapter);

        adapter = new MancareAdapter(lista, getApplicationContext(),R.layout.layoutpersonalizatmancare);


        lv.setAdapter(adapter);
        lv.setOnItemClickListener((parent, view, position, id) -> {
            Toast.makeText(this, lista.get(position).toString(), Toast.LENGTH_LONG).show();
        });

        EditText etCautare = findViewById(R.id.etCautare);
        Button btnCauta = findViewById(R.id.btnCauta);

        btnCauta.setOnClickListener(v -> {
            String text = etCautare.getText().toString();
            Mancare gasita = MancareDatabase.getInstance(this).mancareDao().getByDenumire(text);

            if (gasita != null) {
                Toast.makeText(this, "Gasit:\n" + gasita, Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(this, "Nu exista " + text, Toast.LENGTH_SHORT).show();
            }
        });

        lv.setOnItemLongClickListener((parent, view, position, id) -> {

//            MancareDao dao = MancareDatabase.getInstance(this).mancareDao();
//            Mancare dinBaza = dao.getByDenumire(lista.get(position).getDenumire());
//            if (dinBaza != null) {
//                dao.delete(dinBaza);
//            }
//            lista.remove(position);
//
//            String denumire = lista.get(position).getDenumire();
//
//
//
//
//
//            Intent intent = new Intent();
//            intent.putExtra("lista", new ArrayList<>(lista));
//            setResult(RESULT_OK, intent);

            Mancare m = lista.get(position);

            SharedPreferences sp = getSharedPreferences("favorite", MODE_PRIVATE);

            SharedPreferences.Editor editor = sp.edit();

            String valoare = m.getDenumire() + ";" + m.getCalorii() + ";"
                    + m.isVegetarian() + ";" + m.getTip() + ";"
                    + m.getPicant() + ";" + m.getRating() + ";"
                    + m.getBucatarie();

            editor.putString(m.getDenumire(), valoare);
            editor.apply();
            Toast.makeText(this, m.getDenumire() + " adaugat la favorite", Toast.LENGTH_SHORT).show();

            return true;
        });
    }
}
