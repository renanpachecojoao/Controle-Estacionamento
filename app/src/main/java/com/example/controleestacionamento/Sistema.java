package com.example.controleestacionamento;

import java.util.ArrayList;
import java.util.List;

public class Sistema {

    public static List<Registro> registros = new ArrayList<>();

    public static void adicionarRegistro(Registro r) {
        registros.add(r);
    }

    public static Registro buscarPorPlaca(String placa) {

        for (Registro r : registros) {
            if (r.veiculo.placa.equalsIgnoreCase(placa) && r.saida == null) {
                return r;
            }
        }

        return null;
    }

    public static List<Registro> listarTodos() {
        return registros;
    }

    public static List<Registro> veiculosNoPatio() {
        List<Registro> lista = new ArrayList<>();

        for (Registro r : registros) {
            if (r.saida == null) {
                lista.add(r);
            }
        }

        return lista;
    }
}
