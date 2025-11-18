package com.jojosaka.grillbros.service.option;

import com.jojosaka.grillbros.exception.ResourceNotFoundException;
import com.jojosaka.grillbros.model.FoodItem;
import com.jojosaka.grillbros.model.Option;
import com.jojosaka.grillbros.repository.FoodItemRepository;
import com.jojosaka.grillbros.repository.OptionRepository;
import com.jojosaka.grillbros.request.OptionRequest;
import com.jojosaka.grillbros.service.fooditem.IFoodItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class OptionService implements IOptionService{

    private final OptionRepository optionRepository;
    private final FoodItemRepository foodItemRepository;
    private final IFoodItemService foodItemService;

    @Override
    public void saveOptions(List<OptionRequest> options, Long foodItemId) {
        FoodItem foodItem = foodItemService.getFoodItemById(foodItemId);
        for (OptionRequest option : options) {
            Option newOption = new Option();
            newOption.setFoodItem(foodItem);
            newOption.setName(option.getName());
            newOption.setExtraPrice(option.getExtraPrice());

            optionRepository.save(newOption);
        }
    }

    @Override
    public Option getOptionById(Long id) {
        return optionRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Option not found"));
    }

    @Override
    public void deleteOptionById(Long id) {
        optionRepository.findById(id).ifPresentOrElse(optionRepository::delete,
                () -> {
                throw new ResourceNotFoundException("Option not found");
        });
    }

    @Override
    public List<Option> getAllOptions() {
        return optionRepository.findAll();
    }

    @Override
    public Option updateOption(Long optionId, String newName, BigDecimal price) {
        return Optional.ofNullable(getOptionById(optionId)).map(oldOption -> {
            oldOption.setName(newName);
            oldOption.setExtraPrice(price);
            return optionRepository.save(oldOption);
        }).orElseThrow(() -> new ResourceNotFoundException("Option not found"));
    }

    @Override
    public List<Option> getAllOptionsForFoodItem(Long foodItemId) {
        return foodItemRepository.findById(foodItemId)
                .map(FoodItem::getOptions)
                .orElseThrow(() -> new ResourceNotFoundException("Food item not found"));
    }
}
