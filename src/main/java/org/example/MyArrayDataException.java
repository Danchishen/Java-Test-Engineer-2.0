package org.example;

public class MyArrayDataException extends Exception {
    private int row;
    private int col;

    public MyArrayDataException(int row, int col, Throwable cause) {
        // Передаем сообщение с точными координатами в родительский класс
        super("Неверные данные в ячейке [" + row + "][" + col + "]", cause);
    }
}
