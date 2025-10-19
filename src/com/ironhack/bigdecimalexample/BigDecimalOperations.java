package com.ironhack.bigdecimalexample;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class BigDecimalOperations {

    // Method to round BigDecimal to nearest hundredth
    public double roundToHundredth(BigDecimal number) {
        return number.setScale(2, RoundingMode.HALF_UP).doubleValue();
    }

    // Method to reverse the sign and round to nearest tenth
    public double reverseSignAndRoundToTenth(BigDecimal number) {
        BigDecimal reversed = number.negate();
        return reversed.setScale(1, RoundingMode.HALF_UP).doubleValue();
    }

    // Main method to test
    public static void main(String[] args) {
        BigDecimalOperations operations = new BigDecimalOperations();

        BigDecimal num1 = new BigDecimal("4.2545");
        BigDecimal num2 = new BigDecimal("1.2345");
        BigDecimal num3 = new BigDecimal("-45.67");

        System.out.println("Round to hundredth: " + operations.roundToHundredth(num1)); // 4.25
        System.out.println("Reverse sign and round to tenth (1.2345): " + operations.reverseSignAndRoundToTenth(num2)); // -1.2
        System.out.println("Reverse sign and round to tenth (-45.67): " + operations.reverseSignAndRoundToTenth(num3)); // 45.7
    }
}
