package org.example;

public class Park {
    private String parkName;
    private String city;
    private String address;

    public Park(String parkName, String city, String address) {
        this.parkName = parkName;
        this.address = address;
        this.city = city;
    }

    public class Attraction {
        private String name;
        private String workingHours;
        private double cost;


        public Attraction(String name, String workingHours, double cost) {
            this.name = name;
            this.workingHours = workingHours;
            this.cost = cost;
        }

        public void printAttractionInfo() {
            System.out.println("Парк: " + parkName);
            System.out.println("Аттракцион: " + name);
            System.out.println("Время работы: " + workingHours);
            System.out.printf("Стоимость: %.2f руб.\n", cost);
            System.out.println("--------------------------------");
        }
    }
}
