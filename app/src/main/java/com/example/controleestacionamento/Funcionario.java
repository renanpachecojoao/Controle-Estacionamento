package com.example.controleestacionamento;

public class Funcionario {
    String nome;
    String cargo; // atendente ou gerente

    public Funcionario(String nome, String cargo) {
        this.nome = nome;
        this.cargo = cargo;
    }

    @Override
    public String toString() {
        return "Funcionário: " + nome + " | Cargo: " + cargo;
    }
}
