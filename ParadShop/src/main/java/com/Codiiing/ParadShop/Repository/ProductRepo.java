package com.Codiiing.ParadShop.Repository;

import com.Codiiing.ParadShop.Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepo extends JpaRepository<Product, Long> {
    public List<Product> findByCategoryName(String name);
    public List<Product> findByCategoryNameAndBrand(String name, String brand);
}
