package com.example.controleestacionamento;

public class Mensalista {
    String nome;
    String telefone;
    String placa;
    double valorMensal;

    public Mensalista(String nome, String telefone, String placa, double valorMensal) {
        this.nome = nome;
        this.telefone = telefone;
        this.placa = placa;
        this.valorMensal = valorMensal;
    }

    @Override
    public String toString() {
        return "Nome: " + nome +
                "\nTelefone: " + telefone +
                "\nPlaca: " + placa +
                "\nValor Mensal: R$ " + valorMensal;
    }
}