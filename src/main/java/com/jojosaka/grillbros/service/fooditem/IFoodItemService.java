package com.jojosaka.grillbros.service.fooditem;

import com.jojosaka.grillbros.model.Category;
import com.jojosaka.grillbros.model.FoodItem;
import com.jojosaka.grillbros.request.AddFoodItemRequest;

import java.util.List;

public interface IFoodItemService {
    FoodItem addFoodItem(AddFoodItemRequest request);
    FoodItem getFoodItemById(Long id);
    void deleteFoodItemById(Long id);
    FoodItem updateFoodItem(Long itemId, AddFoodItemRequest request);
    List<FoodItem> getAllFoodItems();
    List<FoodItem> getFoodItemsByCategory(String category);
    List<FoodItem> getFoodItemsByName(String name);
}
