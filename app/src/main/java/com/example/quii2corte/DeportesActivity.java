package com.example.quii2corte;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class DeportesActivity extends AppCompatActivity {

    Button btnVolver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_deportes);

        btnVolver = findViewById(R.id.btnVolver);

        SharedPreferences datos = getSharedPreferences("datos", MODE_PRIVATE);
        String nombre = datos.getString("nombre", "");
        int edad = datos.getInt("edad", 0);

        btnVolver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }
}