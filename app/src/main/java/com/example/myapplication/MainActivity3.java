package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity3 extends AppCompatActivity {

    private LinearLayout menuHome;
    private LinearLayout menuAdicionar;
    private LinearLayout menuRelatorio;

    private EditText edtNome;
    private EditText edtQuantidade;
    private EditText edtPreco;

    private Spinner spCategoria;

    private Button btnSalvar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main3);

        // MENUS
        menuHome = findViewById(R.id.menuHome);
        menuAdicionar = findViewById(R.id.menuAdicionar);
        menuRelatorio = findViewById(R.id.menuRelatorio);

        // CAMPOS
        edtNome = findViewById(R.id.edtNome);
        edtQuantidade = findViewById(R.id.edtQuantidade);
        edtPreco = findViewById(R.id.edtPreco);

        spCategoria = findViewById(R.id.spCategoria);

        btnSalvar = findViewById(R.id.btnSalvar);


        String[] categorias = {
                "Selecione uma categoria",
                "Periféricos",
                "Computadores",
                "Celulares",
                "Acessórios",
                "Componentes",
                "Jogos",
                "Redes / Internet"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                categorias
        );

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spCategoria.setAdapter(adapter);

        menuHome.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity3.this, MainActivity2.class);
            startActivity(intent);
        });

        menuAdicionar.setOnClickListener(v -> {

        });

        menuRelatorio.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity3.this, MainActivity4.class);
            startActivity(intent);
        });


        btnSalvar.setOnClickListener(v -> {

            String nome = edtNome.getText().toString().trim();
            String quantidade = edtQuantidade.getText().toString().trim();
            String preco = edtPreco.getText().toString().trim();
            String categoria = spCategoria.getSelectedItem().toString();

            if (nome.isEmpty()) {
                edtNome.setError("Digite o nome do produto");
                return;
            }

            if (quantidade.isEmpty()) {
                edtQuantidade.setError("Digite a quantidade");
                return;
            }

            if (preco.isEmpty()) {
                edtPreco.setError("Digite o preço");
                return;
            }

            if (categoria.equals("Selecione uma categoria")) {
                Toast.makeText(this, "Selecione uma categoria", Toast.LENGTH_SHORT).show();
                return;
            }

            Toast.makeText(
                    MainActivity3.this,
                    "Produto salvo com sucesso!",
                    Toast.LENGTH_SHORT
            ).show();

            edtNome.setText("");
            edtQuantidade.setText("");
            edtPreco.setText("");
            spCategoria.setSelection(0);
        });
    }
}