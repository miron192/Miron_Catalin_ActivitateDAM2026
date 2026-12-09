package com.example.myapplication;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity3 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main3);
        ListView lv = findViewById(R.id.miron_catalin_listLV);
        List<Tableta> list = (ArrayList<Tableta>) getIntent().getSerializableExtra("list");
        ArrayAdapter<Tableta> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, list);
        lv.setAdapter(adapter);

        lv.setOnItemClickListener((parent, view, position, id)->{
            Tableta t= list.get(position);
            Toast.makeText(MainActivity3.this, t.toString(),Toast.LENGTH_LONG).show();
        });

        lv.setOnItemLongClickListener((parent, view, position, id)->{
            Tableta t = list.get(position);
            t.setSpatiuMemorie(t.getSpatiuMemorie()-t.getSpatiuMemorie()/10);
            adapter.notifyDataSetChanged();
            return true;

        });


    }
}