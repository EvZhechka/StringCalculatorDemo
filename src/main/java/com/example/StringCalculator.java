package com.example;

import java.util.ArrayList;
import java.util.List;

public class StringCalculator {
    public static int add(String numbers) {
        if (numbers == null || numbers.isEmpty()) {
            return 0;
        }
        String[] parts = numbers.split("[,\n]");
        int sum = 0;
        List<Integer> negatives = new ArrayList<>();
        for (String part : parts) {
            if (part.trim().isEmpty()) continue;
            int num = Integer.parseInt(part.trim());
            if (num < 0) {
                negatives.add(num);
            }
            sum += num;
        }
        if (!negatives.isEmpty()) {
            throw new IllegalArgumentException("Отрицательные числа не поддерживаются: " + negatives);
        }
        return sum;
    }
}