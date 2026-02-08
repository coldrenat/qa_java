package com.example;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.*;
import static org.mockito.Mockito.mock;

@RunWith(MockitoJUnitRunner.class)
public class AlexLionTest {

    @Mock
    Predator predator;

    @Test
    public void testAlexConstructor() throws Exception {
        AlexLion alex = new AlexLion(predator);
        assertTrue("Алекс должен быть самцом", alex.doesHaveMane());
    }

    @Test
    public void testGetKittens() throws Exception {
        AlexLion alex = new AlexLion(predator);
        assertEquals("У Алекса нет котят", 0, alex.getKittens());
    }

    @Test
    public void testGetFriends() throws Exception {
        AlexLion alex = new AlexLion(predator);
        List<String> expectedFriends = Arrays.asList("Марти", "Глория", "Мелман");
        assertEquals("Друзья Алекса должны соответствовать", expectedFriends, alex.getFriends());
    }

    @Test
    public void testGetPlaceOfLiving() throws Exception {
        AlexLion alex = new AlexLion(predator);
        assertEquals("Алекс живет в Нью-Йоркском зоопарке",
                "Нью-Йоркский зоопарк", alex.getPlaceOfLiving());
    }

    @Test
    public void testAlexIsLion() throws Exception {
        AlexLion alex = new AlexLion(predator);
        assertTrue("Алекс должен быть львом", alex instanceof Lion);
    }
}