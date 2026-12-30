package br.com.sortlab;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class OrdenadorTest {

    @Test
    void bubbleSortDeveOrdenarValores() {
        assertArrayEquals(new int[]{1, 2, 3, 4, 5},
                Ordenador.ordenar(new int[]{5, 1, 4, 2, 3}, "Bubble Sort").valores());
    }

    @Test
    void insertionSortDeveOrdenarValoresNegativosEDuplicados() {
        assertArrayEquals(new int[]{-3, 0, 2, 2, 8},
                Ordenador.ordenar(new int[]{2, -3, 8, 2, 0}, "Insertion Sort").valores());
    }

    @Test
    void quickSortDeveOrdenarArrayVazio() {
        assertArrayEquals(new int[]{},
                Ordenador.ordenar(new int[]{}, "QuickSort").valores());
    }

    @Test
    void ordenacaoNaoDeveAlterarArrayOriginal() {
        int[] original = {4, 1, 3};
        Ordenador.ordenar(original, "QuickSort");
        assertArrayEquals(new int[]{4, 1, 3}, original);
    }

    @Test
    void deveRejeitarAlgoritmoDesconhecido() {
        assertThrows(IllegalArgumentException.class,
                () -> Ordenador.ordenar(new int[]{3, 1}, "Merge Sort"));
    }
}
