package com.incubyte;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class StringCalculatorService {
    public int add(String numbers) {
        if (numbers == null || numbers.isEmpty()) {
            return 0;
        }

        String delimiter = ",";
        String numbersToProcess = numbers;

        // Handle custom delimiter
        if (numbers.startsWith("//")) {
            int delimiterEnd = numbers.indexOf('\n');
            delimiter = numbers.substring(2, delimiterEnd);
            numbersToProcess = numbers.substring(delimiterEnd + 1);
        }

        // Replace newlines with commas for unified processing
        numbersToProcess = numbersToProcess.replace('\n', ',');
        
        // Split by delimiter (escape special regex characters)
        String[] numberArray = numbersToProcess.split(Pattern.quote(delimiter));
        
        List<Integer> negatives = new ArrayList<>();
        int sum = 0;

        for (String numberStr : numberArray) {
            if (!numberStr.trim().isEmpty()) {
                int number = Integer.parseInt(numberStr.trim());
                if (number < 0) {
                    negatives.add(number);
                } else {
                    sum += number;
                }
            }
        }

        if (!negatives.isEmpty()) {
            throw new IllegalArgumentException("negatives not allowed: " + 
                String.join(", ", negatives.stream().map(String::valueOf).toArray(String[]::new)));
        }

        return sum;
    }
}
