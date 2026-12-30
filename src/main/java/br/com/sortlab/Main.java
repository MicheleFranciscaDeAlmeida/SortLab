package br.com.sortlab;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner SCANNER = new Scanner(System.in);
    private static final List<Integer> numeros = new ArrayList<>();

    public static void main(String[] args) {
        boolean executando = true;

        System.out.println("==================================");
        System.out.println("             SORTLAB");
        System.out.println("     Laboratório de Ordenação");
        System.out.println("==================================");

        while (executando) {
            exibirMenu();
            int opcao = lerInteiro("Escolha uma opção: ");

            switch (opcao) {
                case 1 -> inserirNumeros();
                case 2 -> exibirNumeros();
                case 3 -> executarOrdenacao("Bubble Sort");
                case 4 -> executarOrdenacao("Insertion Sort");
                case 5 -> executarOrdenacao("QuickSort");
                case 6 -> compararAlgoritmos();
                case 0 -> {
                    executando = false;
                    System.out.println("Até a próxima!");
                }
                default -> System.out.println("Opção inválida. Tente novamente.");
            }
        }
    }

    private static void exibirMenu() {
        System.out.println("\n----------- MENU -----------");
        System.out.println("1 - Inserir números");
        System.out.println("2 - Exibir lista original");
        System.out.println("3 - Ordenar com Bubble Sort");
        System.out.println("4 - Ordenar com Insertion Sort");
        System.out.println("5 - Ordenar com QuickSort");
        System.out.println("6 - Comparar algoritmos");
        System.out.println("0 - Sair");
        System.out.println("----------------------------");
    }

    private static void inserirNumeros() {
        System.out.println("\nDigite os números separados por espaço.");
        System.out.println("Exemplo: 45 12 89 3 27 10 56");
        System.out.print("> ");

        String entrada = SCANNER.nextLine().trim();
        if (entrada.isEmpty()) {
            System.out.println("Nenhum número foi informado.");
            return;
        }

        String[] valores = entrada.split("\\s+");
        List<Integer> novosNumeros = new ArrayList<>();

        try {
            for (String valor : valores) {
                novosNumeros.add(Integer.parseInt(valor));
            }
            numeros.clear();
            numeros.addAll(novosNumeros);
            System.out.println(numeros.size() + " número(s) inserido(s) com sucesso.");
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida. Digite somente números inteiros.");
        }
    }

    private static void exibirNumeros() {
        if (numeros.isEmpty()) {
            System.out.println("A lista está vazia. Insira alguns números primeiro.");
            return;
        }
        System.out.println("Lista original: " + numeros);
    }

    private static void executarOrdenacao(String algoritmo) {
        if (!validarLista()) return;

        int[] entrada = converterParaArray();
        ResultadoOrdenacao resultado = Ordenador.ordenar(entrada, algoritmo);

        System.out.println("\nAlgoritmo: " + algoritmo);
        System.out.println("Lista original: " + numeros);
        System.out.println("Lista ordenada: " + resultado.valoresComoLista());
        exibirMetricas(resultado);
    }

    private static void compararAlgoritmos() {
        if (!validarLista()) return;

        System.out.println("\nComparação (cada algoritmo recebe uma cópia da lista):");
        System.out.printf("%-16s %14s %16s %14s%n",
                "Algoritmo", "Tempo (ms)", "Comparações", "Trocas");
        System.out.println("--------------------------------------------------------------");

        String[] algoritmos = {"Bubble Sort", "Insertion Sort", "QuickSort"};
        for (String algoritmo : algoritmos) {
            ResultadoOrdenacao resultado =
                    Ordenador.ordenar(converterParaArray(), algoritmo);

            System.out.printf("%-16s %14.6f %16d %14d%n",
                    algoritmo,
                    resultado.tempoEmMilissegundos(),
                    resultado.comparacoes(),
                    resultado.trocas());
        }
        System.out.println("\nObservação: tempos muito pequenos variam entre execuções.");
    }

    private static void exibirMetricas(ResultadoOrdenacao resultado) {
        System.out.printf("Tempo: %.6f ms%n", resultado.tempoEmMilissegundos());
        System.out.println("Comparações: " + resultado.comparacoes());
        System.out.println("Trocas/movimentações: " + resultado.trocas());
    }

    private static boolean validarLista() {
        if (numeros.isEmpty()) {
            System.out.println("A lista está vazia. Insira alguns números primeiro.");
            return false;
        }
        return true;
    }

    private static int[] converterParaArray() {
        return numeros.stream().mapToInt(Integer::intValue).toArray();
    }

    private static int lerInteiro(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = SCANNER.nextLine().trim();
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Digite uma opção numérica válida.");
            }
        }
    }
}
