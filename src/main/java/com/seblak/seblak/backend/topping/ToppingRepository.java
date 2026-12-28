package com.seblak.seblak.backend.topping;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ToppingRepository extends JpaRepository<Topping, Integer> {
    List<Topping> findByTersediaTrue();
}