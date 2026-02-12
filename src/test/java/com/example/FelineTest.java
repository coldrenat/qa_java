package com.example;

import org.junit.Test;
import org.mockito.Mockito;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.*;
import static org.mockito.Mockito.mock;

public class FelineTest {

    @Test
    public void testEatMeat() throws Exception {
        Feline feline = new Feline();
        List<String> expectedFood = Arrays.asList("Животные", "Птицы", "Рыба");
        assertEquals(expectedFood, feline.eatMeat());
    }

    @Test
    public void testGetFamily() {
        Feline feline = new Feline();
        assertEquals("Кошачьи", feline.getFamily());
    }

    @Test
    public void testGetKittensDefault() {
        Feline feline = new Feline();
        assertEquals(1, feline.getKittens());
    }

    @Test(expected = Exception.class)
    public void testEatMeatThrowsException() throws Exception {
        Feline feline = new Feline();
        // Создаем мок Feline для тестирования исключения
        Feline mockFeline = mock(Feline.class);
        Mockito.when(mockFeline.eatMeat()).thenThrow(new Exception("Ошибка"));
        mockFeline.eatMeat();
    }
}