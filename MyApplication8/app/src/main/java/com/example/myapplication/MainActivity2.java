package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewTreeLifecycleOwner;

public class MainActivity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);

        EditText et = findViewById(R.id.miron_catalin_modelET);
        CheckBox cb = findViewById(R.id.miron_catalin_5gCB);
        Spinner sp = findViewById(R.id.miron_catalin_memorieSP);

        Button btn = findViewById(R.id.miron_catalin_salveazaBTN);

        btn.setOnClickListener(v->{
            Tableta t = new Tableta(et.getText().toString(), Integer.parseInt(sp.getSelectedItem().toString().replace("GB","")), cb.isChecked());
            Bundle bundle = new Bundle();
            bundle.putSerializable("tableta",t);
            Intent intent = new Intent(MainActivity2.this, MainActivity.class);
            intent.putExtras(bundle);
            setResult(RESULT_OK, intent);
            finish();
        });
        }
}