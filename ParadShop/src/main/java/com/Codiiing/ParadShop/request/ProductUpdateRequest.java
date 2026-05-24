package com.Codiiing.ParadShop.request;

import com.Codiiing.ParadShop.Model.Category;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductUpdateRequest {

    private long id;
    private String name;
    private String brand;
    private BigDecimal price;
    private int inventory;
    private String Description;

    private Category category;
}
