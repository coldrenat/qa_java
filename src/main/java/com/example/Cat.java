package com.example;

import java.util.List;

public class Cat {

    private Feline feline;  // Зависимость от Feline

    public Cat(Feline feline) {
        this.feline = feline;
    }

    public String getSound() {
        return "Мяу";
    }

    public List<String> getFood() throws Exception {
        return feline.eatMeat();
    }
}