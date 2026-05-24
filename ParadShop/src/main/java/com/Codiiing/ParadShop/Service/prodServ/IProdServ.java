package com.Codiiing.ParadShop.Service.prodServ;

import com.Codiiing.ParadShop.Exceptions.productNotFoundException;
import com.Codiiing.ParadShop.Model.Product;
import com.Codiiing.ParadShop.request.AddProduct;
import com.Codiiing.ParadShop.request.ProductUpdateRequest;

import java.util.List;

public interface IProdServ {
    Product addProduct(AddProduct prod);
    Product updateProduct(ProductUpdateRequest prod);
    Product getProductById(Long Id) throws productNotFoundException;
    void updateProd (Product prod);
    void deleteProdById(Long Id);
    void deleteAllprod();

    List<Product> getAllProducts();


}
