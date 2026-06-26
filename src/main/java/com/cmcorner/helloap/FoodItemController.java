package com.cmcorner.helloap;

import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cmcorner.helloap.repository.FoodItemRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.cmcorner.helloap.entity.FoodItems;

@RestController
@RequestMapping("/api/foods")
public class FoodItemController {

    private FoodItemRepository foodItemRepository;

    public FoodItemController(FoodItemRepository foodItemRepository) {
        this.foodItemRepository = foodItemRepository;
    }

    @GetMapping
    public List<FoodItems> getAllItems() {
        return foodItemRepository.findAll();
    }

@PostMapping
public FoodItems createFoodItem(@RequestBody FoodItems foodItem) {
    return foodItemRepository.save(foodItem);
}
}
