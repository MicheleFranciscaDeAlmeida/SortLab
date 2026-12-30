package br.com.sortlab;

import java.util.Arrays;
import java.util.List;

public record ResultadoOrdenacao(
        int[] valores,
        long tempoEmNanosegundos,
        long comparacoes,
        long trocas) {

    public ResultadoOrdenacao {
        valores = Arrays.copyOf(valores, valores.length);
    }

    @Override
    public int[] valores() {
        return Arrays.copyOf(valores, valores.length);
    }

    public List<Integer> valoresComoLista() {
        return Arrays.stream(valores).boxed().toList();
    }

    public double tempoEmMilissegundos() {
        return tempoEmNanosegundos / 1_000_000.0;
    }
}
