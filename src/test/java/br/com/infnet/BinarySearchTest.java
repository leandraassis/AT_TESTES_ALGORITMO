package br.com.infnet;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BinarySearchTest {

    private final BinarySearch binarySearch = new BinarySearch();

    @Test
    void deveEncontrarElementoNoInicioDoArray() {
        Integer[] array = {10, 20, 30, 40};
        assertEquals(0, binarySearch.find(array, 10));
    }

    @Test
    void deveEncontrarElementoNoMeioDoArray() {
        Integer[] array = {4, 8, 12, 16, 20};
        assertEquals(2, binarySearch.find(array, 12));
    }

    @Test
    void deveEncontrarElementoNoFimDoArray() {
        Integer[] array = {2, 4, 6, 8, 10};
        assertEquals(4, binarySearch.find(array, 10));
    }

    @Test
    void deveRetornarMenosUmQuandoElementoNaoExiste() {
        Integer[] array = {1, 2, 3, 4, 5};
        assertEquals(-1, binarySearch.find(array, 6));
    }

    @Test
    void deveEncontrarUmaOcorrenciaQuandoDuplicados() {
        Integer[] array = {1, 2, 2, 2, 3};
        int index = binarySearch.find(array, 2);

        assertTrue(index >= 1 && index <= 3);
    }

    @Test
    void deveEncontrarElementoEmArrayDeStrings() {
        String[] array = {"Ellie", "Aloy", "Ciri", "Lara"};
        assertEquals(1, binarySearch.find(array, "Aloy"));
    }

    @Test
    void deveRetornarMenosUmQuandoNaoEncontrar() {
        String[] array = {"Ellie", "Aloy", "Ciri", "Lara"};
        assertEquals(-1, binarySearch.find(array, "Arthur"));
    }

    @Test
    void deveFalharQuandoChaveNula() {
        Integer[] array = {1, 2, 3};
        assertThrows(NullPointerException.class, () -> binarySearch.find(array, null));
    }

    @Test
    void deveRetornarMenosUmQuandoArrayVazio() {
        Integer[] array = {};
        assertEquals(-1, binarySearch.find(array, 1));
    }

}

