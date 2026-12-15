package com.example.sem4;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ActivatePreferate extends AppCompatActivity {
    private List<Mancare> favorite = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_activate_preferate);


        SharedPreferences sp = getSharedPreferences("favorite", MODE_PRIVATE);
        Map<String, ?> toate = sp.getAll();
        for (Object valoare : toate.values()) {
            Mancare m = citesteMancare(valoare.toString());
            if (m != null) favorite.add(m);
        }

        ListView lv = findViewById(R.id.preferateLV);
        MancareAdapter adapter = new MancareAdapter(favorite, getApplicationContext(),
                R.layout.layoutpersonalizatmancare);
        lv.setAdapter(adapter);

    }
    private Mancare citesteMancare(String text) {
        String[] p = text.split(";");
        return new Mancare(
                p[0],
                Integer.parseInt(p[1]),
                Boolean.parseBoolean(p[2]),
                p[3],
                Boolean.parseBoolean(p[4]),
                Float.parseFloat(p[5]),
                p[6]);
    }
}