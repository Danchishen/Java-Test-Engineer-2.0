package org.example;

public class Animal {
    protected String name;
    protected int runLimit;
    protected int swimLimit;
    private static int animalCount = 0;

    public Animal(String name, int runLimit, int swimLimit){
        this.name = name;
        this.runLimit = runLimit;
        this.swimLimit = swimLimit;
        animalCount++;
    }

    public static int getAnimalCount(){
        return animalCount;
    }

    public void run(int distance){
        if (distance <= runLimit){
            System.out.println(name + " пробежал " + distance + " м.");
        } else {
            System.out.println(name + " не может пробежать " + distance + " м. Лимит: " + runLimit + " м." );
        }
    }

    public void swim(int distance){
        if(swimLimit == 0){
            System.out.println(name + " не умеет плавать.");
        }
        else if (distance <= swimLimit){
            System.out.println(name + " проплыл " + distance + " м.");
        } else {
            System.out.println(name + " не может проплыть " + distance + " м. Лимит: " + swimLimit + " м." );
        }
    }
}
