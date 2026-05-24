package com.Codiiing.ParadShop.Repository;

import com.Codiiing.ParadShop.Model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CatRepo extends JpaRepository<Category,Long> {
    Category findByName(String name);
}
