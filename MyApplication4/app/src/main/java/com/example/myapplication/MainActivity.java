package com.example.myapplication;

import android.app.AlertDialog;
import android.content.Intent;
import android.content.res.XmlResourceParser;
import android.icu.text.IDNA;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
    }
    @Override
    public boolean onOptionsItemSelected(MenuItem item){
        int id = item.getItemId();
        if(id == R.id.preluare){
            try {
                List<Cafea> lista = citesteXml();

                ListView lv = findViewById(R.id.cafeleLv);
                ArrayAdapter<Cafea> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, lista);
                lv.setAdapter(adapter);
                new AlertDialog.Builder(this)
                        .setTitle(R.string.dlg_titlu)
                        .setMessage(getString(R.string.msg_incarcate, lista.size()))
                        .setPositiveButton(R.string.ok, null)
                        .show();
            } catch (XmlPullParserException | IOException e) {
                throw new RuntimeException(e);
            }

            return true;
        }
        if(id == R.id.bd){
            return true;
        }
        if(id == R.id.info){
            startActivity(new Intent(this, Statistica.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private List<Cafea> citesteXml() throws XmlPullParserException, IOException{
        List<Cafea> lista = new ArrayList<>();
        XmlResourceParser parser = getResources().getXml(R.xml.cafele);
        int eveniment = parser.getEventType();
        while(eveniment != XmlPullParser.END_DOCUMENT){
            if(eveniment == XmlPullParser.START_TAG && parser.getName().equals("cafea")){
                String denumire = parser.getAttributeValue(null, "denumire");
                boolean lapte = Boolean.parseBoolean(parser.getAttributeValue(null, "contineLapte"));
                double pret = Double.parseDouble(parser.getAttributeValue(null,"pret"));
                int volum = Integer.parseInt(parser.getAttributeValue(null, "volum"));

                lista.add(new Cafea(denumire, lapte, volum, pret));
            }
            eveniment= parser.next();
        }
        parser.close();
        return lista;
    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu){
        getMenuInflater().inflate(R.menu.menu_principal, menu);
        return true;
    }


}