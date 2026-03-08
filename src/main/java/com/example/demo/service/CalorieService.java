package com.example.demo.service;

import com.example.demo.model.Product;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class CalorieService {

    // Хранилище продуктов (пока в памяти, потом заменим на БД)
    private List<Product> products = new ArrayList<>();

    // Конструктор с начальными продуктами
    public CalorieService() {
        // Добавляем начальные продукты как в твоем калькуляторе
        products.add(new Product("яблоко", 52));
        products.add(new Product("банан", 89));
        products.add(new Product("хлеб", 265));
    }

    // Получить все продукты
    public List<Product> getAllProducts() {
        return products;
    }

    // Найти продукт по имени
    public Product findProductByName(String name) {
        return products.stream()
                .filter(p -> p.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }

    // Добавить новый продукт
    public Product addProduct(String name, int calories) {
        // Проверяем, существует ли уже такой продукт
        if (findProductByName(name) != null) {
            throw new IllegalArgumentException("Продукт '" + name + "' уже существует!");
        }

        Product newProduct = new Product(name, calories);
        products.add(newProduct);
        return newProduct;
    }

    // Получить калорийность продукта
    public Integer getCalories(String name) {
        Product product = findProductByName(name);
        return product != null ? product.getCalories() : null;
    }

    // Удалить продукт
    public boolean deleteProduct(String name) {
        return products.removeIf(p -> p.getName().equalsIgnoreCase(name));
    }

    // Обновить калорийность продукта
    public Product updateProduct(String name, int newCalories) {
        Product product = findProductByName(name);
        if (product != null) {
            product.setCalories(newCalories);
        }
        return product;
    }
}