package com.seblak.seblak.backend.topping;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/topping")
public class ToppingController {

    private final ToppingRepository toppingRepository;

    public ToppingController(ToppingRepository toppingRepository) {
        this.toppingRepository = toppingRepository;
    }

    @GetMapping
    public List<Topping> getAvailableToppings() {
        return toppingRepository.findByTersediaTrue();
    }
}