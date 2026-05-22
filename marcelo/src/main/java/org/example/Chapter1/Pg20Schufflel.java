package org.example.Chapter1;

// 3
public class Schufflel {
    public static void main(String[] args) {
        // 5
        int x = 3;

        // 7
        while(x > 0) {
            // 4
            if (x > 2) {
                System.out.print("a");
            }
            // 2
            if (x == 2) {
                System.out.print("b c");
            }
            // 1
            if (x == 1) {
                System.out.print("d");
                x = x - 1;
            }
            // 6
            x = x - 1;
            System.out.print("-");
        }
    }
}
