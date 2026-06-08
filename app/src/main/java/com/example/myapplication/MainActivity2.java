package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity2 extends AppCompatActivity {

    private LinearLayout menuHome;
    private LinearLayout menuAdicionar;
    private LinearLayout menuRelatorio;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        menuHome = findViewById(R.id.menuHome);
        menuAdicionar = findViewById(R.id.menuAdicionar);
        menuRelatorio = findViewById(R.id.menuRelatorio);

        menuHome.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity2.this, MainActivity2.class);
            startActivity(intent);
        });

        menuAdicionar.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity2.this, MainActivity3.class);
            startActivity(intent);
        });

        menuRelatorio.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity2.this, MainActivity4.class);
            startActivity(intent);
        });
    }
}