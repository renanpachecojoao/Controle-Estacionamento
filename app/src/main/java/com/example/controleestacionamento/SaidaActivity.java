package com.example.controleestacionamento;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class SaidaActivity extends AppCompatActivity {

    EditText edtPlaca;
    Button btnSaida;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_saida);

        edtPlaca = findViewById(R.id.edtPlacaSaida);
        btnSaida = findViewById(R.id.btnSaida);

        btnSaida.setOnClickListener(v -> {

            String placa = edtPlaca.getText().toString();

            Registro r = Sistema.buscarPorPlaca(placa);

            if (r == null) {
                Toast.makeText(this, "Carro não encontrado!", Toast.LENGTH_SHORT).show();
                return;
            }

            Saida saida = new Saida();
            double valor = saida.finalizarSaida(r);

            Toast.makeText(this, "Total: R$ " + valor, Toast.LENGTH_LONG).show();
        });
    }
}