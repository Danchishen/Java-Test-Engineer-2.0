package org.example;

public class Main {
    public static void main(String[] args) {

        String[][] correctArray = {
                {"1", "2", "3", "4"},
                {"5", "6", "7", "8"},
                {"9", "10", "11", "12"},
                {"13", "14", "15", "16"}
        };

        String[][] wrongSizeArray = {
                {"1", "2", "3"},
                {"5", "6", "7"},
                {"9", "10", "11"}
        };

        String[][] wrongDataArray = {
                {"1", "2", "3", "4"},
                {"5", "НЕ ЧИСЛО", "7", "8"},
                {"9", "10", "11", "12"},
                {"13", "14", "15", "16"}
        };

        try {
            int result = processArray(correctArray);
            System.out.println("Результат расчета корректного массива: " + result);
        } catch (MyArraySizeException | MyArrayDataException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        try {
            processArray(wrongSizeArray);
        } catch (MyArraySizeException | MyArrayDataException e) {
            System.out.println("Перехвачено исключение: " + e.getMessage());
        }

        try {
            processArray(wrongDataArray);
        } catch (MyArraySizeException | MyArrayDataException e) {
            System.out.println("Перехвачено исключение: " + e.getMessage());
        }

        System.out.println("---------------------------------");

        try {
            generateIndexException();
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Перехвачено стандартное исключение: " + e.toString());
        }
    }


    public static int processArray(String[][] array) throws MyArraySizeException, MyArrayDataException {
        if (array.length != 4) {
            throw new MyArraySizeException("Размер массива должен быть строго 4х4 (неверное количество строк: " + array.length + ")");
        }

        for (int i = 0; i < array.length; i++) {
            if (array[i].length != 4) {
                throw new MyArraySizeException("Размер массива должен быть строго 4х4 (в строке " + i + " элементов: " + array[i].length + ")");
            }
        }

        int sum = 0;

        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                try {
                    sum += Integer.parseInt(array[i][j]);
                } catch (NumberFormatException e) {
                    throw new MyArrayDataException(i, j, e);
                }
            }
        }

        return sum;
    }

    public static void generateIndexException() {
        int[] smallArray = new int[2];
        int missingElement = smallArray[5];
    }
}
