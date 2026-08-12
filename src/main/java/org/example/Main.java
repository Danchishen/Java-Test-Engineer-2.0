package org.example;

import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        System.out.println("Задание 1:");
        printThreeWords();

        System.out.println("\nЗадание 2:");
        checkSumSign();

        System.out.println("\nЗадание 3:");
        printColor();

        System.out.println("\nЗадание 4:");
        compareNumbers();

        System.out.println("\nЗадание 5:");
        System.out.println(isSumInRange(10, 5));

        System.out.println("\nЗадание 6:");
        checkSign(-5);

        System.out.println("\nЗадание 7:");
        System.out.println(isNegative(-10));

        System.out.println("\nЗадание 8:");
        printStringMultipleTimes("Оно работает!", 3);

        System.out.println("\nЗадание 9:");
        int checkYear = 2026; // В задании не указано как реализовать передачу...
        System.out.println(checkYear + " год високосный? " + isLeapYear(checkYear));

        System.out.println("\nЗадание 10:");
        invertArray();

        System.out.println("\nЗадание 11:");
        fillArray();

        System.out.println("\nЗадание 12:");
        multiplyLessThanSix();

        System.out.println("\nЗадание 13:");
        fillDiagonal();

        System.out.println("\nЗадание 14:");
        int[] customArray = createArray(5, 9);
        System.out.println(Arrays.toString(customArray));
    }

    //

    // 1.
    public static void printThreeWords() {
        System.out.println("Orange");
        System.out.println("Banana");
        System.out.println("Apple");
    }

    // 2.
    public static void checkSumSign() {
        int a = 7;
        int b = -4;
        if ((a + b) >= 0) {
            System.out.println("Сумма положительная");
        } else {
            System.out.println("Сумма отрицательная");
        }
    }

    // 3.
    public static void printColor() {
        int value = 37;
        if (value <= 0) {
            System.out.println("Красный");
        } else if (value > 0 && value <= 100) {
            System.out.println("Желтый");
        } else {
            System.out.println("Зеленый");
        }
    }

    // 4.
    public static void compareNumbers() {
        int a = 88;
        int b = 10;
        if (a >= b) {
            System.out.println("a >= b");
        } else {
            System.out.println("a < b");
        }
    }

    // 5.
    public static boolean isSumInRange(int a, int b) {
        int sum = a + b;
        return sum >= 10 && sum <= 20;
    }

    // 6.
    public static void checkSign(int number) {
        if (number >= 0) {
            System.out.println("Число положительное");
        } else {
            System.out.println("Число отрицательное");
        }
    }

    // 7.
    public static boolean isNegative(int number) {
        return number < 0;
    }

    // 8.
    public static void printStringMultipleTimes(String str, int times) {
        for (int i = 0; i < times; i++) {
            System.out.println(str);
        }
    }

    // 9.
    public static boolean isLeapYear(int year) {
        if (year % 400 == 0) {
            return true;
        } else if (year % 100 == 0) {
            return false;
        } else {
            return year % 4 == 0;
        }
    }

    // 10.
    public static void invertArray() {
        int[] arr = {1, 1, 0, 0, 1, 0, 1, 1, 0, 0};
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 1) {
                arr[i] = 0;
            } else {
                arr[i] = 1;
            }
        }
        System.out.println(Arrays.toString(arr));
    }

    // 11.
    public static void fillArray() {
        int[] arr = new int[100];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = i + 1;
        }
        System.out.println(Arrays.toString(arr));
    }

    // 12.
    public static void multiplyLessThanSix() {
        int[] arr = {1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1};
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 6) {
                arr[i] *= 2;
            }
        }
        System.out.println(Arrays.toString(arr));
    }

    // 13.
    public static void fillDiagonal() {
        int size = 5; // можно передовать размерность в качестве аргумента, но в задании явно не прописан этот момент.
        int[][] matrix = new int[size][size];
        for (int i = 0; i < size; i++) {
            matrix[i][i] = 1;
            matrix[i][size - 1 - i] = 1;
        }
        for (int i = 0; i < size; i++) {
            System.out.println(Arrays.toString(matrix[i]));
        }
    }

    // 14.
    public static int[] createArray(int len, int initialValue) {
        int[] arr = new int[len];
        Arrays.fill(arr, initialValue); // стандартный метод Java для быстрого заполнения
       //заполнение через цикл описано ниже и закомментиравано:)
        /* for (int i = 0; i < arr.length; i++) {
            arr[i] = initialValue;
        }*/
        return arr;
    }
}