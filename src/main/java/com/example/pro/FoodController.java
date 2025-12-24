package com.example.pro;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5175")
@RestController
@RequestMapping("/api/foods")
public class FoodController {

    @GetMapping
    public List<Food> getFoods() {
        return List.of(
                new Food("Chicken Breast", 165, 31, 0, 4),
                new Food("Rice", 130, 3, 28, 1),
                new Food("Eggs", 155, 13, 1, 11),
                new Food("Banana", 105, 1, 27, 0),
                new Food("Oats", 389, 17, 66, 7)
        );
    }
}
