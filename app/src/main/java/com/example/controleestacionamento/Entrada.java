package com.example.controleestacionamento;

import java.util.UUID;

public class Entrada {

    public Registro registrarEntrada(String placa, String modelo) {

        Veiculo veiculo = new Veiculo(placa, modelo);

        Registro r = new Registro(
                UUID.randomUUID().toString(),
                veiculo
        );

        Sistema.adicionarRegistro(r);

        return r;
    }
}