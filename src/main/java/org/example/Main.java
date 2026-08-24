package org.example;

public class Main {
    public static void main(String[] args) {

        Dog barbos = new Dog("Барбос");
        Dog sharik = new Dog("Шарик");
        Cat barsik = new Cat("Барсик");
        Cat dobik = new Cat("Добик");

        barbos.run(150);
        sharik.swim(5);
        barsik.run(250);
        dobik.swim(3);

        //Вывод количества животных, собак котов.
        /*System.out.println("Всего животных: " + Animal.getAnimalCount());
        System.out.println("Всего собак: " + Dog.getDogCount());
        System.out.println("Всего котов: " + Cat.getCatCount());*/

        Cat[] cats = new Cat[3];
        cats[0] = new Cat("Гарфилд");
        cats[1] = new Cat("Кот в сапогах");
        cats[2] = new Cat("Том");

        Bowl bowl = new Bowl(30);

        int[] appetites = {15, 20, 10};

        for (int i = 0; i < cats.length; i++) {
            cats[i].eat(bowl, appetites[i]);
        }

        System.out.println("\n=== Информация о сытости котов ===");
        for (Cat cat : cats) {
            cat.printSatietyInfo();
        }

        // Добавление еды
        //bowl.addFood(25);

        //---------------------------------------Задание_2-----------------------------------------------//
        System.out.println("---------------------------------------Задание_2-----------------------------------------------");

        Shape[] shapes = new Shape[3];
        shapes[0] = new Circle(7.0, "Сизый", "Лиловый");
        shapes[1] = new Rectangle(3.0, 3.0, "Ораньжевый", "Черный");
        shapes[2] = new Triangle(3.0, 4.0, 5.0, "Серый", "Серый");

        for (Shape shape : shapes) {
            System.out.println("Фигура: " + shape.getClass().getSimpleName());
            System.out.printf("Периметр: %.2f\n", shape.getPerimeter());
            System.out.printf("Площадь: %.2f\n", shape.getArea());
            System.out.println("Цвет фона: " + shape.getFillColor());
            System.out.println("Цвет границ: " + shape.getBorderColor());
            System.out.println("---------------------------------");
        }
    }
}