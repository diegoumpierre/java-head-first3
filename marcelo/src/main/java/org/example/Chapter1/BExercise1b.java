package org.example.Chapter1;

public class BExercise1b {
    public static void main(String[] args) {
        int x = 5;
        while (x > 1) {
            if (x == 3) { // 2nd
                System.out.print("Small x");
            }
            x = x - 1; // 1st
        }
    }
}
