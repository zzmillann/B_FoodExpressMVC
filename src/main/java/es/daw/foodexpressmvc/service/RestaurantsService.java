package es.daw.foodexpressmvc.service;

import es.daw.foodexpressmvc.dto.RestaurantDTO;
import es.daw.foodexpressmvc.exception.ConnectionApiRestException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.security.Principal;
import java.util.Arrays;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RestaurantsService {

    private final WebClient webClientAPI;

    public List<RestaurantDTO> getAllRestaurants(){

        RestaurantDTO[] restaurants;

        try {
            restaurants = webClientAPI
                    .get()
                    .uri("/restaurants")
                    .retrieve()
                    .bodyToMono(RestaurantDTO[].class)
                    .block(); //asíncrono
        }catch (Exception e){
            // Pendiente crear excepción propia
            // Pendiente crear Globla ExceptionHancler: que lea la exceión y redirija a api-error
            //
            throw new ConnectionApiRestException("Could not connect to FoodExpress API");
        }

        return Arrays.asList(restaurants);



    }

public RestaurantDTO createRestaurant(RestaurantDTO restaurantDTO){

        String token = "";
        RestaurantDTO restaurant;

    try {
        restaurant = webClientAPI
                .post()
                .uri("/restaurants")
                .bodyValue(restaurantDTO)
                .retrieve()
                .bodyToMono(RestaurantDTO.class)
                .block(); //asíncrono
    }catch (Exception e){
        // Pendiente crear excepción propia
        // Pendiente crear Globla ExceptionHancler: que lea la exceión y redirija a api-error
        //
        throw new ConnectionApiRestException("Could not connect to FoodExpress API");
    }

    return restaurant;


}




    public RestaurantDTO findbyId(Long id){

        RestaurantDTO restaurant;

        try {
            restaurant = webClientAPI
                    .get()
                    .uri("/restaurants/{id}",id)
                    .retrieve()
                    .bodyToMono(RestaurantDTO.class)
                    .block(); //asíncrono
        }catch (Exception e){
            // Pendiente crear excepción propia
            // Pendiente crear Globla ExceptionHancler: que lea la exceión y redirija a api-error
            //
            throw new ConnectionApiRestException("Could not connect to FoodExpress API");
        }

        return restaurant;



    }



    public void update(Long id, RestaurantDTO restaurantDTO){

        String token = "";

        try {
             webClientAPI
                    .put()
                    .uri("/restaurants/{id}",id)
                     .header(HttpHeaders.AUTHORIZATION,"Bearer "+token)
                     .bodyValue(restaurantDTO);
        }catch (Exception e){
            // Pendiente crear excepción propia
            // Pendiente crear Globla ExceptionHancler: que lea la exceión y redirija a api-error
            //
            throw new ConnectionApiRestException("Could not connect to FoodExpress API");
        }

        return ;



    }


}
