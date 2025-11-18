package com.jojosaka.grillbros.service.option;

import com.jojosaka.grillbros.model.FoodItem;
import com.jojosaka.grillbros.model.Option;
import com.jojosaka.grillbros.request.OptionRequest;

import java.math.BigDecimal;
import java.util.List;

public interface IOptionService {
    void saveOptions(List<OptionRequest> options, Long foodItemId);
    Option getOptionById(Long id);
    void deleteOptionById(Long id);
    List<Option> getAllOptions();
    Option updateOption(Long optionId, String newName, BigDecimal price);
    List<Option> getAllOptionsForFoodItem(Long foodItemId);
}
