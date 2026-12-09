package com.example.myapplication;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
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

    List<Telefon> telefoaneLS = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        TextView tv= findViewById(R.id.rezultatTV);
        Button btnExtragere = findViewById(R.id.extragereBTN);

        btnExtragere.setOnClickListener(v->{
            try {
                String json = citesteRaw(R.raw.telefoane);
                List<Telefon> telefoaneLS = new ArrayList<>();
                JSONArray arr = new JSONArray(json);
                for(int i =0;i< arr.length();i++){
                    JSONObject obj = arr.getJSONObject(i);
                    Telefon t = new Telefon(obj.getString("marca"), obj.getString("model"), obj.getDouble("pret"), obj.getInt("an"));
                    telefoaneLS.add(t);
                }
                StringBuilder sb = new StringBuilder();
                for(Telefon t :telefoaneLS){
                    sb.append(t).append("\n");
                }

                tv.setText(sb.toString());

                Log.i("Size", String.valueOf(telefoaneLS.size()));
            } catch (JSONException e) {
                throw new RuntimeException(e);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
    }

    private String citesteRaw(int resId) throws IOException {
        InputStream is = getResources().openRawResource(resId);
        BufferedReader br = new BufferedReader(new InputStreamReader(is));
        StringBuilder sb= new StringBuilder();
        String linie;
        while ((linie = br.readLine())!= null) {
        sb.append(linie);
        }
        br.close();
        return sb.toString();
        }
    }
