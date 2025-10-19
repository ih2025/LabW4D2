package com.ironhack.intexample;

import java.util.Arrays;

public class IntVector implements IntList {

    private int[] numbers;
    private int size;

    public IntVector() {
        this.numbers = new int[20];
        this.size = 0;
    }

    @Override
    public void add(int number) {
        if (size == numbers.length) {
            // Double the size
            numbers = Arrays.copyOf(numbers, numbers.length * 2);
        }
        numbers[size++] = number;
    }

    @Override
    public int get(int id) {
        if (id >= 0 && id < size) {
            return numbers[id];
        } else {
            throw new IndexOutOfBoundsException("Index " + id + " out of bounds");
        }
    }
}
