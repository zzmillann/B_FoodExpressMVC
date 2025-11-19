package es.daw.foodexpressmvc.controller;

import es.daw.foodexpressmvc.dto.DishDTO;
import es.daw.foodexpressmvc.dto.RestaurantDTO;
import es.daw.foodexpressmvc.service.DishesService;
import es.daw.foodexpressmvc.service.RestaurantsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
@Controller
@RequiredArgsConstructor
public class DishController {

    private final DishesService dishesService;

    @GetMapping("/dishes")
    public String listRestaurants(Model model) {

        List<DishDTO> dishes = dishesService.getAllDishes();

        model.addAttribute("dishes", dishes);

        return "dishes";

    }


}
