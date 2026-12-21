package com.fooddelivery.controller;

import com.fooddelivery.entity.FoodItem;
import com.fooddelivery.service.FoodItemService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/food-items")
public class FoodItemController {

    private final FoodItemService foodItemService;

    public FoodItemController(FoodItemService foodItemService) {
        this.foodItemService = foodItemService;
    }

    // CREATE: POST http://localhost:8080/api/food-items?restaurantId=1&categoryId=1
    @PostMapping
    public ResponseEntity<FoodItem> createFoodItem(
            @RequestParam Long restaurantId,
            @RequestParam Long categoryId,
            @RequestBody FoodItem foodItem) {
        FoodItem saved = foodItemService.createFoodItem(restaurantId, categoryId, foodItem);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // READ ALL: GET http://localhost:8080/api/food-items
    @GetMapping
    public ResponseEntity<List<FoodItem>> getAllFoodItems() {
        return ResponseEntity.ok(foodItemService.getAllFoodItems());
    }

    // READ ONE: GET http://localhost:8080/api/food-items/1
    @GetMapping("/{id}")
    public ResponseEntity<FoodItem> getFoodItemById(@PathVariable Long id) {
        return ResponseEntity.ok(foodItemService.getFoodItemById(id));
    }

    // FILTER BY RESTAURANT: GET http://localhost:8080/api/food-items/restaurant/1
    @GetMapping("/restaurant/{restaurantId}")
    public ResponseEntity<List<FoodItem>> getByRestaurant(@PathVariable Long restaurantId) {
        return ResponseEntity.ok(foodItemService.getFoodItemsByRestaurant(restaurantId));
    }

    // FILTER BY CATEGORY: GET http://localhost:8080/api/food-items/category/1
    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<FoodItem>> getByCategory(@PathVariable Long categoryId) {
        return ResponseEntity.ok(foodItemService.getFoodItemsByCategory(categoryId));
    }

    // UPDATE: PUT http://localhost:8080/api/food-items/1
    @PutMapping("/{id}")
    public ResponseEntity<FoodItem> updateFoodItem(
            @PathVariable Long id,
            @RequestBody FoodItem foodItem) {
        return ResponseEntity.ok(foodItemService.updateFoodItem(id, foodItem));
    }

    // DELETE: DELETE http://localhost:8080/api/food-items/1
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFoodItem(@PathVariable Long id) {
        foodItemService.deleteFoodItem(id);
        return ResponseEntity.noContent().build();
    }
}