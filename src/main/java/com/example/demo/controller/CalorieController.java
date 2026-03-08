package com.example.demo.controller;

import com.example.demo.model.Product;
import com.example.demo.service.CalorieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/calories")
public class CalorieController {

    @Autowired
    private CalorieService calorieService;

    // Получить все продукты
    // GET http://localhost:8080/api/calories/products
    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return calorieService.getAllProducts();
    }

    // Получить калорийность продукта по имени
    // GET http://localhost:8080/api/calories/product?name=яблоко
    @GetMapping("/product")
    public ResponseEntity<?> getProductCalories(@RequestParam String name) {
        Integer calories = calorieService.getCalories(name);

        if (calories != null) {
            Map<String, Object> response = new HashMap<>();
            response.put("product", name);
            response.put("calories", calories);
            return ResponseEntity.ok(response);
        } else {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Продукт '" + name + "' не найден");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        }
    }

    // Добавить новый продукт
    // POST http://localhost:8080/api/calories/products
    // Body: { "name": "апельсин", "calories": 43 }
    @PostMapping("/products")
    public ResponseEntity<?> addProduct(@RequestBody Product product) {
        try {
            Product newProduct = calorieService.addProduct(
                    product.getName(),
                    product.getCalories()
            );
            return ResponseEntity.status(HttpStatus.CREATED).body(newProduct);
        } catch (IllegalArgumentException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }
    }

    // Удалить продукт
    // DELETE http://localhost:8080/api/calories/products/яблоко
    @DeleteMapping("/products/{name}")
    public ResponseEntity<?> deleteProduct(@PathVariable String name) {
        boolean deleted = calorieService.deleteProduct(name);

        if (deleted) {
            Map<String, String> response = new HashMap<>();
            response.put("message", "Продукт '" + name + "' удален");
            return ResponseEntity.ok(response);
        } else {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Продукт '" + name + "' не найден");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        }
    }

    // Обновить калорийность продукта
    // PUT http://localhost:8080/api/calories/products/яблоко?calories=55
    @PutMapping("/products/{name}")
    public ResponseEntity<?> updateProduct(
            @PathVariable String name,
            @RequestParam int calories) {

        Product updated = calorieService.updateProduct(name, calories);

        if (updated != null) {
            return ResponseEntity.ok(updated);
        } else {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Продукт '" + name + "' не найден");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        }
    }

    // Проверка работы (как в твоем switch)
    // GET http://localhost:8080/api/calories/check/яблоко
    @GetMapping("/check/{name}")
    public String checkProduct(@PathVariable String name) {
        Integer calories = calorieService.getCalories(name);
        if (calories != null) {
            return name + " " + calories + " ккал";
        } else {
            return "Продукт '" + name + "' не найден";
        }
    }
}