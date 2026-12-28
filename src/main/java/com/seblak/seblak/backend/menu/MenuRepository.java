package com.seblak.seblak.backend.menu;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MenuRepository extends JpaRepository<Menu, Integer> {
    List<Menu> findByTersediaTrue();
}