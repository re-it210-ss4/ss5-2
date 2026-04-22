package com.restaurant.bai2.controller;

import com.restaurant.common.model.Dish;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.ArrayList;
import java.util.List;

@Controller
public class DishController {

    @GetMapping("/bai2/dishes")
    public String listDishes(Model model) {
        List<Dish> dishList = new ArrayList<>();

        dishList.add(new Dish(1, "Phở Bò", 50000, true));
        dishList.add(new Dish(2, "Bún Chả", 45000, false));
        dishList.add(new Dish(3, "Cơm Tấm", 40000, true));

        model.addAttribute("dishes", dishList);
        return "dish-list";
    }
}