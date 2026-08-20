package org.example;


public class Main {
        public static void main(String[] args) {

                Product[] productsArray = new Product[5];
                productsArray[0] = new Product("Samsung S25 Ultra", "01.02.2025", "Samsung Corp.", "Korea", 5599.00, true);
                productsArray[1] = new Product("iPhone 16 Pro", "10.09.2024", "Apple Inc.", "USA", 4999.50, false);
                productsArray[2] = new Product("PlayStation 5 Pro", "15.11.2024", "Sony Interactive Ent.", "Japan", 3500.00, true);
                productsArray[3] = new Product("MacBook Air M3", "20.03.2024", "Apple Inc.", "USA", 6200.00, false);
                productsArray[4] = new Product("Xiaomi 14 Ultra", "25.02.2024", "Xiaomi Corp.", "China", 3999.90, false);

                //Вывод в консоль
                /* for(int i = 0; i < productsArray.length; i++){
                        productsArray[i].getInfo();
                }*/
                Park victoryPark = new Park("Парк Победы", "Белгород","ул. Попова, 1");

                Park.Attraction[] attractionsArray = new Park.Attraction[3];
                attractionsArray[0] = victoryPark.new Attraction("Батут", "10:00 - 22:00", 500.00);
                attractionsArray[1] = victoryPark.new Attraction("Колесо обозрения", "09:00 - 23:00", 400.00);
                attractionsArray[2] = victoryPark.new Attraction("Качель", "10:00 - 20:00", 250.50);

                //Вывод в консоль
                /*System.out.println("=== Список аттракционов ===");
                for (int i = 0; i < attractionsArray.length; i++) {
                        if (attractionsArray[i] != null) {
                                attractionsArray[i].printAttractionInfo();
                        }

                }*/
        }
}
