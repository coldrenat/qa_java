package com.example;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.*;

@RunWith(Parameterized.class)
public class AnimalTest {

    private final String animalKind;
    private final List<String> expectedFood;
    private final boolean shouldThrowException;

    public AnimalTest(String animalKind, List<String> expectedFood, boolean shouldThrowException) {
        this.animalKind = animalKind;
        this.expectedFood = expectedFood;
        this.shouldThrowException = shouldThrowException;
    }

    @Parameterized.Parameters
    public static Object[][] getData() {
        return new Object[][] {
                {"Травоядное", Arrays.asList("Трава", "Различные растения"), false},
                {"Хищник", Arrays.asList("Животные", "Птицы", "Рыба"), false},
                {"Неизвестный", null, true}
        };
    }

    @Test
    public void testGetFood() throws Exception {
        Animal animal = new Animal();

        if (shouldThrowException) {
            try {
                animal.getFood(animalKind);
                fail("Должно было выбросить исключение");
            } catch (Exception e) {
                assertEquals("Неизвестный вид животного, используйте значение Травоядное или Хищник",
                        e.getMessage());
            }
        } else {
            List<String> actualFood = animal.getFood(animalKind);
            assertEquals("Еда должна соответствовать типу животного", expectedFood, actualFood);
        }
    }

    @Test
    public void testGetFamily() {
        Animal animal = new Animal();
        String expected = "Существует несколько семейств: заячьи, беличьи, мышиные, кошачьи, псовые, медвежьи, куньи";
        assertEquals("Должно возвращаться описание семейств", expected, animal.getFamily());
    }
}