package com.example.controleestacionamento;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnEntrada, btnSaida, btnRelatorio;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnEntrada = findViewById(R.id.btnEntrada);
        btnSaida = findViewById(R.id.btnSaida);
        btnRelatorio = findViewById(R.id.btnRelatorio);

        btnEntrada.setOnClickListener(v ->
                startActivity(new Intent(this, EntradaActivity.class))
        );

        btnSaida.setOnClickListener(v ->
                startActivity(new Intent(this, SaidaActivity.class))
        );

        btnRelatorio.setOnClickListener(v ->
                startActivity(new Intent(this, RelatorioActivity.class))
        );
    }
}