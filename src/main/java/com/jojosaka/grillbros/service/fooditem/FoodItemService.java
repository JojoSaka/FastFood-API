package com.jojosaka.grillbros.service.fooditem;

import com.jojosaka.grillbros.exception.FoodItemNotFoundException;
import com.jojosaka.grillbros.model.Category;
import com.jojosaka.grillbros.model.FoodItem;
import com.jojosaka.grillbros.request.AddFoodItemRequest;
import com.jojosaka.grillbros.repository.CategoryRepository;
import com.jojosaka.grillbros.repository.FoodItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class FoodItemService implements IFoodItemService {

    private final FoodItemRepository foodItemRepository;
    private final CategoryRepository categoryRepository;

    @Override
    public FoodItem addFoodItem(AddFoodItemRequest request) {
        Category category = Optional.ofNullable(categoryRepository.findByName(request.getCategory().getName()))
                .orElseGet(() -> {
                    Category newCategory = new Category(request.getCategory().getName());
                    return categoryRepository.save(newCategory);
                });

        request.setCategory(category);
        return foodItemRepository.save(createFoodItem(request, category));
    }

    private FoodItem createFoodItem(AddFoodItemRequest request, Category category) {
        return new FoodItem(
                request.getName(),
                request.getDescription(),
                request.getPrice(),
                request.isAvailable(),
                category
        );
    }

    @Override
    public FoodItem getFoodItemById(Long id) {
        return foodItemRepository.findById(id).
                orElseThrow(() -> new FoodItemNotFoundException("FoodItem not found")
                );
    }

    @Override
    public void deleteFoodItemById(Long id) {
        foodItemRepository.findById(id).
                ifPresentOrElse(foodItemRepository::delete, () ->
                {throw new FoodItemNotFoundException("FoodItem not found");
                });
    }

    @Override
    public FoodItem updateFoodItem(Long id, AddFoodItemRequest request) {
        FoodItem foodItem = getFoodItemById(id);
        foodItem.setName(request.getName());
        foodItem.setDescription(request.getDescription());
        foodItem.setPrice(request.getPrice());
        foodItem.setAvailable(request.isAvailable());
        Category category = Optional.ofNullable(categoryRepository.findByName(request.getCategory().getName()))
                .orElseGet(() -> {
                    Category newCategory = new Category(request.getCategory().getName());
                    return categoryRepository.save(newCategory);
                });

        foodItem.setCategory(category);

        return foodItemRepository.save(foodItem);
    }

    @Override
    public List<FoodItem> getAllFoodItems() {
        return foodItemRepository.findAll();
    }

    @Override
    public List<FoodItem> getFoodItemsByCategory(String categoryName) {
        return foodItemRepository.findByCategory_Name(categoryName);
    }


    @Override
    public List<FoodItem> getFoodItemsByName(String name) {
        return foodItemRepository.findByName(name);
    }
}
