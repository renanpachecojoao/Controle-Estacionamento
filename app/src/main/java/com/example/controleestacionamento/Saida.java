package com.example.controleestacionamento;

public class Saida {

    public double finalizarSaida(Registro r) {

        r.registrarSaida();

        CalculoService calc = new CalculoService();
        return calc.calcular(r);
    }
}