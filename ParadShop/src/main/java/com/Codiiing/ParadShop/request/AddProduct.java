package com.Codiiing.ParadShop.request;

import com.Codiiing.ParadShop.Model.Category;
import com.Codiiing.ParadShop.Model.Image;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class AddProduct {

    private long id;
    private String name;
    private String brand;
    private BigDecimal price;
    private int inventory;
    private String Description;

    private Category category;

    private List<Image> images;

}
