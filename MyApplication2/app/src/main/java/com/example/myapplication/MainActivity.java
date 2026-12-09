package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Butonul Informatii: deschide a doua activitate
        Button btnInfo = findViewById(R.id.infoBTN);
        btnInfo.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, InformatiiActivity.class);
            startActivity(intent);
        });

        // Butonul Extragere date: citeste JSON-ul, il parseaza in List<Telefon>, afiseaza + Log
        TextView tv = findViewById(R.id.rezultatTV);
        Button btnExtragere = findViewById(R.id.extragereBTN);
        btnExtragere.setOnClickListener(v -> {
            try {
                String json = citesteRaw(R.raw.telefoane);
                List<Telefon> lista = new ArrayList<>();
                JSONArray arr = new JSONArray(json);
                for (int i = 0; i < arr.length(); i++) {
                    JSONObject obj = arr.getJSONObject(i);
                    Telefon t = new Telefon(obj.getString("marca"), obj.getString("model"),
                            obj.getDouble("pret"), obj.getInt("an"));
                    lista.add(t);
                }

                StringBuilder sb = new StringBuilder();
                for (Telefon t : lista) {
                    sb.append(t).append("\n");
                }
                tv.setText(sb.toString());

                Log.i(getString(R.string.log_tag), getString(R.string.msg_incarcate, lista.size()));
            } catch (IOException | JSONException e) {
                tv.setText(R.string.msg_eroare);
            }
        });
    }

    private String citesteRaw(int resId) throws IOException {
        InputStream is = getResources().openRawResource(resId);
        BufferedReader br = new BufferedReader(new InputStreamReader(is));
        StringBuilder sb = new StringBuilder();
        String linie;
        while ((linie = br.readLine()) != null) {
            sb.append(linie);
        }
        br.close();
        return sb.toString();
    }
}
