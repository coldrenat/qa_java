package com.example;

import java.util.List;

public interface Predator {
    // Метод для получения мяса, которое ест хищник
    List<String> eatMeat() throws Exception;
}