package com.example.controleestacionamento;

import java.time.Duration;

public class CalculoService {

    public double calcular(Registro r) {

        if (r.saida == null) {
            return 0;
        }

        Duration tempo = Duration.between(r.entrada, r.saida);

        long horas = tempo.toHours();

        if (horas <= 1) {
            return 5.0;
        } else {
            return horas * 10.0;
        }
    }
}