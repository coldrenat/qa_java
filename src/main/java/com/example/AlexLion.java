package com.example;

import java.util.Arrays;
import java.util.List;

public class AlexLion extends Lion {

    // Конструктор, всегда передающий "Самец" в родительский класс
    public AlexLion(Predator predator) throws Exception {
        super("Самец", predator);
    }

    @Override
    public int getKittens() {
        // Переопределение: у Алекса нет львят
        return 0;
    }

    // Метод возвращает список друзей Алекса
    public List<String> getFriends() {
        return Arrays.asList("Марти", "Глория", "Мелман");
    }

    // Метод возвращает место жительства Алекса
    public String getPlaceOfLiving() {
        return "Нью-Йоркский зоопарк";
    }
}