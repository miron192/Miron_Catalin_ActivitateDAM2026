package com.example.myapplication;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity2 extends AppCompatActivity {
    ExecutorService executor = Executors.newSingleThreadExecutor();    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        EditText et = findViewById(R.id.et);
        Button btn = findViewById(R.id.btn);
        TextView tv = findViewById(R.id.tv);
        Spinner sp = findViewById(R.id.sp);

        btn.setOnClickListener(v -> {
            String text = et.getText().toString().trim();
            if (text.isEmpty()) {
                Toast.makeText(this, "Scrie un oras", Toast.LENGTH_SHORT).show();
                return;
            }


        executor.execute(new Runnable(){
            @Override
            public void run(){
                String link = "https://dataservice.accuweather.com/locations/v1/cities/search?apikey=" + MainActivity2.this.getString(R.string.accuweather_key) + "&q="+et.getText();
                try{
                    URL url = new URL(link);
                    HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                    BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                    String linie;
                    StringBuilder builder = new StringBuilder();
                    while ((linie = reader.readLine()) != null) {
                        builder.append(linie);
                    }
                    reader.close();
                    conn.disconnect();

                    String rezultat = builder.toString();

                    JSONArray arr = new JSONArray(rezultat);
                    JSONObject obj = arr.getJSONObject(0);
                    String oras = obj.getString("Key");

                   String spValue =  sp.getSelectedItem().toString();
                   String link1;
                    if (spValue.equals("1zi")) {
                        link1 = "https://dataservice.accuweather.com/forecasts/v1/daily/1day/"+oras+ "?apikey=" + MainActivity2.this.getString(R.string.accuweather_key) + "&metric=true";
                    }else{
                        link1 = "https://dataservice.accuweather.com/forecasts/v1/daily/5day/"+oras+"?apikey=" + MainActivity2.this.getString(R.string.accuweather_key) + "&metric=true";
                    }

                    URL url1 = new URL(link1);
                    HttpURLConnection conn1 = (HttpURLConnection) url1.openConnection();
                    BufferedReader reader1 = new BufferedReader(new InputStreamReader(conn1.getInputStream()));
                    String linie1;
                    StringBuilder builder1 = new StringBuilder();
                    while ((linie1 = reader1.readLine()) != null) {
                        builder1.append(linie1);
                    }
                    reader1.close();
                    conn1.disconnect();

                    String rezultat1 = builder1.toString();

                    JSONArray zile = new JSONObject(rezultat1).getJSONArray("DailyForecasts");
                    StringBuilder afis = new StringBuilder();
                    for (int i = 0; i < zile.length(); i++) {
                        JSONObject zi = zile.getJSONObject(i);
                        JSONObject temp = zi.getJSONObject("Temperature");
                        double min = temp.getJSONObject("Minimum").getDouble("Value");
                        double max = temp.getJSONObject("Maximum").getDouble("Value");
                        afis.append(zi.getString("Date").substring(0, 10))
                                .append("  min: ").append(min)
                                .append("  max: ").append(max).append(" °C\n");
                    }
                    runOnUiThread(() -> tv.setText(afis.toString()));
                } catch (MalformedURLException e) {
                    throw new RuntimeException(e);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
            }

        });
    });
}
}