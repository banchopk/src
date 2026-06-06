package com.example;

public class Main {

    public static void countUp() {
        for (int i = 0; i <= 20; i++) {
            System.out.println("Counting Up: " + i);
        }
    }

    public static void countDown() {
        for (int i = 20; i >= 0; i--) {
            System.out.println("Counting Down: " + i);
        }
    }

    public static void main(String[] args) {
        try {
            Thread t1 = new Thread(() -> countUp());
            t1.start();
            t1.join();

            Thread t2 = new Thread(() -> countDown());
            t2.start();
            t2.join();

            System.out.println("Program Complete.");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}