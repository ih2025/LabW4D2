package com.ironhack.intexample;

public class IntListTest {
    public static void main(String[] args) {
        IntList list1 = new IntArrayList();
        IntList list2 = new IntVector();

        for (int i = 0; i < 25; i++) {
            list1.add(i);
            list2.add(i);
        }

        // Print results
        System.out.println("IntArrayList (index12): " + list1.get(12));
        System.out.println("IntVector (index 12): " + list2.get(12));
    }
}
