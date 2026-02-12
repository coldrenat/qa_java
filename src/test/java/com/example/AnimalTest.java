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
    private final String expectedExceptionMessage;

    public AnimalTest(String animalKind, List<String> expectedFood, boolean shouldThrowException, String expectedExceptionMessage) {
        this.animalKind = animalKind;
        this.expectedFood = expectedFood;
        this.shouldThrowException = shouldThrowException;
        this.expectedExceptionMessage = expectedExceptionMessage;
    }

    @Parameterized.Parameters
    public static Object[][] getData() {
        return new Object[][] {
                {"Травоядное", Arrays.asList("Трава", "Различные растения"), false, null},
                {"Хищник", Arrays.asList("Животные", "Птицы", "Рыба"), false, null},
                {"Неизвестный", null, true, "Неизвестный вид животного, используйте значение Травоядное или Хищник"}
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
                assertEquals(expectedExceptionMessage, e.getMessage());
            }
        } else {
            List<String> actualFood = animal.getFood(animalKind);
            assertEquals(expectedFood, actualFood);
        }
    }

    @Test
    public void testGetFamily() {
        Animal animal = new Animal();
        String expected = "Существует несколько семейств: заячьи, беличьи, мышиные, кошачьи, псовые, медвежьи, куньи";
        assertEquals(expected, animal.getFamily());
    }
}