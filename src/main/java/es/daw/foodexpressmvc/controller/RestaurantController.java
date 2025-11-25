package es.daw.foodexpressmvc.controller;

import es.daw.foodexpressmvc.dto.RestaurantDTO;
import es.daw.foodexpressmvc.service.RestaurantsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/restaurants")
public class RestaurantController {

    private final RestaurantsService  restaurantsService;

    @GetMapping("/")
    public String listRestaurants(Model model) {

        List<RestaurantDTO> restaurants = restaurantsService.getAllRestaurants();

        model.addAttribute("restaurants", restaurants);

        return "restaurants/restaurants";

    }

    @GetMapping("/menu")
    public String showMenu(Principal principal, Model model) {
        model.addAttribute(principal.getName());
        return "restaurants/restaurants-menu";
    }


    @GetMapping("/create")
    public String showForm(Model model, Principal principal) {
        model.addAttribute(principal.getName());
        model.addAttribute("restaurants", new RestaurantDTO());
        model.addAttribute("mode", "create");
        return "restaurants/restaurants-create";
    }


    @PostMapping("/create")
    public String createRestaurant(@ModelAttribute("restaurant") RestaurantDTO restaurantDTO, Model model, Principal principal) {
            RestaurantDTO saved = restaurantsService.createRestaurant(restaurantDTO);
            model.addAttribute( saved);
            return  "restaurants/create-success";

    }

    @PostMapping("/delete/{id}")
    public String deleteRestaurant(@PathVariable("id") int id, Model model ) {

        restaurantsService.delete(id);
        return "redirect:/restaurants";
    }

    @GetMapping("/update/{id}")
    public String updateRestaurant(@PathVariable("id") int id, Model model) {

        model.addAttribute("mode", "update");


        //forma 1  cojo con los getAllrestaurants y filtro
        // forma 2 con webclient



        model.addAttribute("restaurant",);
        return "restaurants/restaurant-form";

    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id, @ModelAttribute("restaurant") RestaurantDTO restaurantDTO) {

        restaurantsService.update(id, restaurantDTO);
        return "redirect:/restaurants";

    }

}
