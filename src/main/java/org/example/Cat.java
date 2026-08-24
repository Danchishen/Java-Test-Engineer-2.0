package org.example;

public class Cat extends Animal {
    private static int catCount = 0;
    private boolean isFull;

    public Cat(String name) {
        super(name, 200, 0);
        this.isFull = false;
        catCount++;
    }

    public static int getCatCount() {
        return catCount;
    }

    public void eat(Bowl bowl, int appetite) {
        boolean success = bowl.decreaseFood(appetite);

        if (success) {
            this.isFull = true;
        }
    }

    public void printSatietyInfo() {
        System.out.println("Кот " + name + ": " + (isFull ? "сыт" : "голоден"));
    }
}