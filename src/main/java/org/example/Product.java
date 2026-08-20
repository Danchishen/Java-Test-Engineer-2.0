package org.example;

    public class Product {
        private String name;
        private String date;
        private String producer;
        private String countryOfOrigin;
        private double cost;
        private boolean status;

        public Product(String name, String date, String producer, String countryOfOrigin, double cost, boolean status) {
            this.name = name;
            this.date = date;
            this.producer = producer;
            this.countryOfOrigin = countryOfOrigin;
            this.cost = cost;
            this.status = status;
        }

        public void getInfo() {
            System.out.println("Название: " + this.name);
            System.out.println("Дата производства: " + this.date);
            System.out.println("Производитель: " + this.producer);
            System.out.println("Страна происхождения: " + this.countryOfOrigin);
            System.out.println("Цена: " + this.cost);
            System.out.println("Состояние бронирования покупателем: " + this.status);
        }

    }
