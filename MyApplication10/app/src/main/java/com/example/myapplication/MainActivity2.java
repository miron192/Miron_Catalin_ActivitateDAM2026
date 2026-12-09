package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        EditText etId = findViewById(R.id.miron_catalin_idET);
        EditText etModel = findViewById(R.id.miron_catalin_modelET);
        Spinner sp = findViewById(R.id.miron_catalin_memorieSP);
        CheckBox cb = findViewById(R.id.miron_catalin_5gCB);
        Button btn = findViewById(R.id.miron_catalin_salveazaBTN);

        btn.setOnClickListener(v -> {
        int id= Integer.parseInt(etId.getText().toString());
        String model = etModel.getText().toString();
        int memorie = Integer.parseInt(sp.getSelectedItem().toString().replace("GB",""));
        boolean g5 = cb.isChecked();
        Tableta t = new Tableta(id,model,memorie,g5);

        Bundle bundle = new Bundle();
            Intent intent = new Intent();
            bundle.putSerializable("tableta",t);
            intent.putExtras(bundle);
            setResult(RESULT_OK, intent);
            finish();


        });
    }
}
