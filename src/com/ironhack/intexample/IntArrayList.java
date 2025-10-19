package com.ironhack.intexample;

import java.util.Arrays;

public class IntArrayList implements IntList {
    private int[] numbers;
    private int size;

    public IntArrayList() {
        this.numbers = new int[10];
        this.size = 0;
    }

    @Override
    public void add(int number) {
        if (size == numbers.length) {
            // Increase size by 50%
            numbers = Arrays.copyOf(numbers, numbers.length + numbers.length / 2);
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