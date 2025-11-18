package com.jojosaka.grillbros.controller;

import com.jojosaka.grillbros.exception.ResourceNotFoundException;
import com.jojosaka.grillbros.model.FoodItem;
import com.jojosaka.grillbros.model.Option;
import com.jojosaka.grillbros.request.OptionRequest;
import com.jojosaka.grillbros.service.fooditem.IFoodItemService;
import com.jojosaka.grillbros.service.option.IOptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.HttpStatus.CONFLICT;
import static org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/options")
public class OptionController {
    private final IOptionService optionService;
    private final IFoodItemService foodItemService;

    @GetMapping("/")
    public ResponseEntity<ApiResponse> getAllOptions() {
        try {
            List<Option> options = optionService.getAllOptions();
            return ResponseEntity.ok(new ApiResponse("Options fetched", options));
        } catch (Exception e) {
            return ResponseEntity.status(INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse("Error", INTERNAL_SERVER_ERROR));
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getOptionById(@PathVariable Long id) {
        try {
            Option option = optionService.getOptionById(id);
            return ResponseEntity.ok(new ApiResponse("Option fetched", option));
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(CONFLICT).body(new ApiResponse(e.getMessage(), null));
        }
    }

    @GetMapping("/food/{fooditemid}")
    public ResponseEntity<ApiResponse> getOptionByFoodItem(@PathVariable("fooditemid") Long foodItemId) {
        try {
            List<Option> options = optionService.getAllOptionsForFoodItem(foodItemId);
            return ResponseEntity.ok(new ApiResponse("Options fetched for food item", options));
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(CONFLICT).body(new ApiResponse(e.getMessage(), null));
        }
    }

    @PostMapping("/add-options/{fooditemid}")
    public ResponseEntity<ApiResponse> addOptions(@PathVariable("fooditemid") Long foodItemId, @RequestBody List<OptionRequest> requests) {
        try {
            FoodItem foodItem = foodItemService.getFoodItemById(foodItemId);
            optionService.saveOptions(requests, foodItemId);
            return ResponseEntity.ok(new ApiResponse("Added options", foodItem));
        } catch (Exception e) {
            return ResponseEntity.status(INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse("Error", INTERNAL_SERVER_ERROR));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteOptions(@PathVariable("id") Long id) {
        try {
            optionService.deleteOptionById(id);
            return ResponseEntity.ok(new ApiResponse("Deleted option", null));
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(CONFLICT).body(new ApiResponse(e.getMessage(), null));
        }
    }
}
