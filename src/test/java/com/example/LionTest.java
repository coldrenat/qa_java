package com.example;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@RunWith(Parameterized.class)
public class LionTest {

    private final String sex;
    private final boolean expectedHasMane;

    public LionTest(String sex, boolean expectedHasMane) {
        this.sex = sex;
        this.expectedHasMane = expectedHasMane;
    }

    @Parameterized.Parameters
    public static Object[][] getData() {
        return new Object[][] {
                {"Самец", true},
                {"Самка", false}
        };
    }

    @Test
    public void testDoesHaveMane() throws Exception {
        Predator predator = mock(Predator.class);
        Lion lion = new Lion(sex, predator);
        assertEquals("Грива должна соответствовать полу", expectedHasMane, lion.doesHaveMane());
    }

    @Test
    public void testGetKittensWithFeline() throws Exception {
        // Создаем реальный Feline вместо мока Predator
        Feline feline = new Feline();
        Lion lion = new Lion("Самец", feline);
        int kittens = lion.getKittens();
        assertEquals("Количество котят должно быть 1", 1, kittens);
    }

    @Test
    public void testGetKittensWithMockPredator() throws Exception {
        // Создаем мок Predator (не Feline)
        Predator predator = mock(Predator.class);
        Lion lion = new Lion("Самец", predator);
        int kittens = lion.getKittens();
        assertEquals("Количество котят должно быть 0 для не-Feline", 0, kittens);
    }

    @Test
    public void testGetFood() throws Exception {
        Predator predator = mock(Predator.class);
        List<String> expectedFood = Arrays.asList("Животные", "Птицы", "Рыба");
        when(predator.eatMeat()).thenReturn(expectedFood);

        Lion lion = new Lion("Самец", predator);
        List<String> actualFood = lion.getFood();
        assertEquals("Еда должна соответствовать хищнику", expectedFood, actualFood);
    }

    @Test(expected = Exception.class)
    public void testInvalidSex() throws Exception {
        Predator predator = mock(Predator.class);
        new Lion("Неизвестный", predator);
    }

    @Test
    public void testGetFoodThrowsException() throws Exception {
        Predator predator = mock(Predator.class);
        when(predator.eatMeat()).thenThrow(new Exception("Ошибка получения еды"));

        Lion lion = new Lion("Самец", predator);
        try {
            lion.getFood();
            fail("Должно было выбросить исключение");
        } catch (Exception e) {
            assertEquals("Ошибка получения еды", e.getMessage());
        }
    }
}