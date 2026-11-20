package com.example;

public class App {
    public static void main(String[] args) {
        System.out.println("=== ЗАПУСК ПРИЛОЖЕНИЯ В ВЕТКЕ MAIN ===");
        int result = StringCalculator.add("10,20,30");
        System.out.println("Результат вычисления калькулятора (10,20,30): " + result);
    }
}