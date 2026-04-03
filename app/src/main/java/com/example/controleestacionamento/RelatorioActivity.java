package com.example.controleestacionamento;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class RelatorioActivity extends AppCompatActivity {

    TextView txtRelatorio;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_relatorio);

        txtRelatorio = findViewById(R.id.txtRelatorio);

        StringBuilder relatorio = new StringBuilder();

        CalculoService calc = new CalculoService();

        for (Registro r : Sistema.listarTodos()) {

            double valor = calc.calcular(r);

            relatorio.append("Placa: ").append(r.veiculo.placa).append("\n");
            relatorio.append("Entrada: ").append(r.entrada).append("\n");
            relatorio.append("Saída: ").append(r.saida).append("\n");
            relatorio.append("Valor: R$ ").append(valor).append("\n");
            relatorio.append("----------------------\n");
        }

        txtRelatorio.setText(relatorio.toString());
    }
}