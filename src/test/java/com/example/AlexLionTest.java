package com.example;

import org.junit.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class AlexLionTest {

    @Test
    public void testAlexConstructor() throws Exception {
        Feline feline = mock(Feline.class);
        AlexLion alex = new AlexLion(feline);
        assertTrue(alex.doesHaveMane());
    }

    @Test
    public void testGetKittens() throws Exception {
        Feline feline = mock(Feline.class);
        AlexLion alex = new AlexLion(feline);
        assertEquals(0, alex.getKittens());
    }

    @Test
    public void testGetFriends() throws Exception {
        Feline feline = mock(Feline.class);
        AlexLion alex = new AlexLion(feline);
        List<String> expectedFriends = Arrays.asList("Марти", "Глория", "Мелман");
        assertEquals(expectedFriends, alex.getFriends());
    }

    @Test
    public void testGetPlaceOfLiving() throws Exception {
        Feline feline = mock(Feline.class);
        AlexLion alex = new AlexLion(feline);
        assertEquals("Нью-Йоркский зоопарк", alex.getPlaceOfLiving());
    }

    @Test
    public void testAlexIsLion() throws Exception {
        Feline feline = mock(Feline.class);
        AlexLion alex = new AlexLion(feline);
        assertTrue(alex instanceof Lion);
    }

    @Test
    public void testAlexGetFood() throws Exception {
        Feline feline = mock(Feline.class);
        List<String> expectedFood = Arrays.asList("Животные", "Птицы", "Рыба");
        when(feline.eatMeat()).thenReturn(expectedFood);

        AlexLion alex = new AlexLion(feline);
        assertEquals(expectedFood, alex.getFood());
    }
}