package com.jojosaka.grillbros.request;

import com.jojosaka.grillbros.model.Category;
import com.jojosaka.grillbros.model.Option;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class AddFoodItemRequest {
    private String name;
    private String description;
    private BigDecimal price;
    private boolean available;
    private Category category;
}
