package com.example;

import java.util.List;

public class Cat {

    private Predator predator; // Зависимость внедряется через конструктор

    // Конструктор с инъекцией зависимости
    public Cat(Feline feline) {
        this.predator = feline;
    }

    // Метод возвращает звук, который издает кот
    public String getSound() {
        return "Мяу";
    }

    // Метод возвращает еду кота (через зависимость Predator)
    public List<String> getFood() throws Exception {
        return predator.eatMeat();
    }
}