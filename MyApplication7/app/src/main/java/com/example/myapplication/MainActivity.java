package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultCaller;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private final List<Tableta> listaTablete = new ArrayList<>();

    private final ActivityResultLauncher<Intent> launcher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),   // parametrul 1: ce fel de acțiune
            result -> {                                              // parametrul 2: ce faci cu rezultatul
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    Bundle bundle = result.getData().getExtras();
                    Tableta t = (Tableta) bundle.getSerializable("tableta");
                    listaTablete.add(t);

                }
            });
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Button introducere = findViewById(R.id.miron_catalin_introducereBTN);
        introducere.setOnClickListener(v -> {

            launcher.launch(new Intent(MainActivity.this, MainActivity2.class));
        });
        Button list = findViewById(R.id.miron_catalin_listBTN);
        list.setOnClickListener(v->{
            Intent intent = new Intent(MainActivity.this, MainActivity3.class);
            intent.putExtra("lista", new ArrayList<>(listaTablete));

            startActivity(intent);
        });

    }

}