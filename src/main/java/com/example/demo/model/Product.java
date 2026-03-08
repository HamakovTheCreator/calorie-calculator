package com.example.demo.model;

    public class Product {
        private String name;
        private int calories;

        public Product() {}

        public Product(String name, int calories) {
            this.name = name;
            this.calories = calories;
        }

        // Геттеры и сеттеры
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public int getCalories() { return calories; }
        public void setCalories(int calories) { this.calories = calories; }

        @Override
        public String toString() {
            return name + " (" + calories + " ккал)";
        }
    }



