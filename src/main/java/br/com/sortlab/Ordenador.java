package br.com.sortlab;

import java.util.Arrays;

public final class Ordenador {

    private Ordenador() {
        // Classe utilitária: não precisa ser instanciada.
    }

    public static ResultadoOrdenacao ordenar(int[] valores, String algoritmo) {
        if (valores == null) {
            throw new IllegalArgumentException("O array não pode ser nulo.");
        }
        if (algoritmo == null) {
            throw new IllegalArgumentException("O algoritmo não pode ser nulo.");
        }

        int[] copia = Arrays.copyOf(valores, valores.length);
        Contadores contadores = new Contadores();

        long inicio = System.nanoTime();

        switch (algoritmo) {
            case "Bubble Sort" -> bubbleSort(copia, contadores);
            case "Insertion Sort" -> insertionSort(copia, contadores);
            case "QuickSort" -> quickSort(copia, 0, copia.length - 1, contadores);
            default -> throw new IllegalArgumentException("Algoritmo desconhecido: " + algoritmo);
        }

        long duracao = System.nanoTime() - inicio;
        return new ResultadoOrdenacao(copia, duracao, contadores.comparacoes, contadores.trocas);
    }

    private static void bubbleSort(int[] valores, Contadores c) {
        for (int fim = valores.length - 1; fim > 0; fim--) {
            boolean houveTroca = false;

            for (int i = 0; i < fim; i++) {
                c.comparacoes++;
                if (valores[i] > valores[i + 1]) {
                    trocar(valores, i, i + 1);
                    c.trocas++;
                    houveTroca = true;
                }
            }

            if (!houveTroca) break;
        }
    }

    private static void insertionSort(int[] valores, Contadores c) {
        for (int i = 1; i < valores.length; i++) {
            int atual = valores[i];
            int j = i - 1;

            while (j >= 0) {
                c.comparacoes++;
                if (valores[j] > atual) {
                    valores[j + 1] = valores[j];
                    c.trocas++;
                    j--;
                } else {
                    break;
                }
            }
            valores[j + 1] = atual;
        }
    }

    private static void quickSort(int[] valores, int inicio, int fim, Contadores c) {
        if (inicio >= fim) return;

        int indicePivo = particionar(valores, inicio, fim, c);
        quickSort(valores, inicio, indicePivo - 1, c);
        quickSort(valores, indicePivo + 1, fim, c);
    }

    private static int particionar(int[] valores, int inicio, int fim, Contadores c) {
        int pivo = valores[fim];
        int menor = inicio - 1;

        for (int atual = inicio; atual < fim; atual++) {
            c.comparacoes++;
            if (valores[atual] <= pivo) {
                menor++;
                if (menor != atual) {
                    trocar(valores, menor, atual);
                    c.trocas++;
                }
            }
        }

        if (menor + 1 != fim) {
            trocar(valores, menor + 1, fim);
            c.trocas++;
        }
        return menor + 1;
    }

    private static void trocar(int[] valores, int i, int j) {
        int temporario = valores[i];
        valores[i] = valores[j];
        valores[j] = temporario;
    }

    private static class Contadores {
        private long comparacoes;
        private long trocas;
    }
}
