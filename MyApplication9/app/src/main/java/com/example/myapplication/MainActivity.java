package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

   private final ArrayList<Tableta> list = new ArrayList<>();

   private ActivityResultLauncher<Intent> launcher = registerForActivityResult(
           new ActivityResultContracts.StartActivityForResult(), result->{
               Bundle bundle = result.getData().getExtras();
               Tableta t= (Tableta) bundle.getSerializable("tableta");
               list.add(t);
           }
   );




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);


        Button btn = findViewById(R.id.miron_catalin_salveazaBTN);
        btn.setOnClickListener(v -> {
                launcher.launch(new Intent(MainActivity.this, MainActivity2.class));
            });
        Button btn1 = findViewById(R.id.miron_catalin_listBTN);
        btn1.setOnClickListener(v->{
            Intent intent = new Intent(MainActivity.this, MainActivity3.class);
            intent.putExtra("list", new ArrayList<Tableta>(list));
            startActivity(intent);
        });
    }
}