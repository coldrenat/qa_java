package com.example;

import java.util.List;

public class Feline extends Animal implements Predator {

    @Override
    public List<String> eatMeat() throws Exception {
        // Использует метод родительского класса для получения еды хищника
        return getFood("Хищник");
    }

    @Override
    public String getFamily() {
        // Переопределяет метод для возврата конкретного семейства
        return "Кошачьи";
    }

    // Метод возвращает количество котят (по умолчанию 1)
    public int getKittens() {
        return getKittens(1);
    }

    // Перегруженный метод с указанием количества котят
    public int getKittens(int kittensCount) {
        return kittensCount;
    }
}