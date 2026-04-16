package com.example.quii2corte;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText edtName, edtEdad;
    Spinner spncategori;
    Button btnEnvio;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtName = findViewById(R.id.edtName);
        edtEdad = findViewById(R.id.edtEdad);
        spncategori = findViewById(R.id.spncategori);
        btnEnvio = findViewById(R.id.btnEnvio);

        String categorias[] = {"Deportes", "Música", "Cine"};

        ArrayAdapter adapter = new ArrayAdapter(this,
                android.R.layout.simple_spinner_item, categorias);

        spncategori.setAdapter(adapter);

        btnEnvio.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String nombre = edtName.getText().toString();
                String edadTexto = edtEdad.getText().toString();
                String categoria = spncategori.getSelectedItem().toString();

                int edad = Integer.parseInt(edadTexto);

                SharedPreferences datos = getSharedPreferences("datos", MODE_PRIVATE);
                SharedPreferences.Editor editor = datos.edit();

                editor.putString("nombre", nombre);
                editor.putInt("edad", edad);
                editor.putString("categoria", categoria);

                editor.commit();

                if (categoria.equals("Deportes")) {

                    Intent i = new Intent(MainActivity.this, DeportesActivity.class);
                    startActivity(i);

                } else if (categoria.equals("Música")) {

                    Intent i = new Intent(MainActivity.this, MusicaActivity.class);
                    startActivity(i);

                } else {

                    Intent i = new Intent(MainActivity.this, CineActivity.class);
                    startActivity(i);
                }
            }
        });
    }
}