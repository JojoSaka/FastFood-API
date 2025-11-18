package com.jojosaka.grillbros.controller;

import com.jojosaka.grillbros.exception.ResourceNotFoundException;
import com.jojosaka.grillbros.model.FoodItem;
import com.jojosaka.grillbros.request.AddFoodItemRequest;
import com.jojosaka.grillbros.service.fooditem.IFoodItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.HttpStatus.CONFLICT;
import static org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/foods")
public class FoodItemController {
    private final IFoodItemService foodItemService;

    @GetMapping("/")
    public ResponseEntity<ApiResponse> getAllFoodItems() {
        try {
            List<FoodItem> foodItems = foodItemService.getAllFoodItems();
            return ResponseEntity.ok(new ApiResponse("foodItems", foodItems));
        } catch (Exception e) {
            return ResponseEntity.status(INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse("Error", INTERNAL_SERVER_ERROR));
        }
    }

    @PostMapping("/add")
    public ResponseEntity<ApiResponse> addFoodItem(@RequestBody AddFoodItemRequest request) {
        try {
            FoodItem newFood = foodItemService.addFoodItem(request);
            return ResponseEntity.ok(new ApiResponse("Food item added", newFood));
        } catch (Exception e) {
            return ResponseEntity.status(INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse("Error", INTERNAL_SERVER_ERROR));
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getFoodItemById(@PathVariable Long id) {
        try {
            FoodItem foodItem = foodItemService.getFoodItemById(id);
            return ResponseEntity.ok(new ApiResponse("foodItem", foodItem));
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(CONFLICT).body(new ApiResponse(e.getMessage(), null));
        }
    }

    @GetMapping("/{category}")
    public ResponseEntity<ApiResponse> getFoodItemByCategory(@PathVariable String category) {
        try {
            List<FoodItem> foodItems = foodItemService.getFoodItemsByCategory(category);
            return ResponseEntity.ok(new ApiResponse("Fooditems for category fetched", foodItems));
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(CONFLICT).body(new ApiResponse(e.getMessage(), null));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> updateFoodItem(@PathVariable Long id, @RequestBody AddFoodItemRequest request) {
        try {
            FoodItem foodItem = foodItemService.updateFoodItem(id, request);
            return ResponseEntity.ok(new ApiResponse("foodItem updated", foodItem));
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(CONFLICT).body(new ApiResponse(e.getMessage(), null));
        }
    }
}
