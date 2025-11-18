package com.jojosaka.grillbros.repository;

import com.jojosaka.grillbros.model.FoodItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FoodItemRepository extends JpaRepository<FoodItem, Long> {
    List<FoodItem> findByCategory_Name(String categoryName);
    List<FoodItem> findByName(String name);
}
