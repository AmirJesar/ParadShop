package com.Codiiing.ParadShop.Service.prodServ;

import com.Codiiing.ParadShop.Exceptions.productNotFoundException;
import com.Codiiing.ParadShop.Model.Category;
import com.Codiiing.ParadShop.Model.Product;
import com.Codiiing.ParadShop.Repository.CatRepo;
import com.Codiiing.ParadShop.Repository.ProductRepo;
import com.Codiiing.ParadShop.prodcutDTO.prodDto;
import com.Codiiing.ParadShop.request.AddProduct;
import com.Codiiing.ParadShop.request.ProductUpdateRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class prodService implements IProdServ{
    private final ProductRepo prodRepo;
    private final CatRepo categoryRepo;





//    public prodDto addProduct(AddProduct request) {
//        Category category = Optional.ofNullable(categoryRepo.findByName(request.getCategory().getName()))
//                .orElseGet(() -> categoryRepo.save(new Category(request.getCategory().getName())));
//
//        request.setCategory(category);
//        Product savedProduct = prodRepo.save(createProduct(request, category));
//        return new prodDto(savedProduct);
//    }
    @Override
    public Product addProduct(AddProduct request) {
        Category category = Optional.ofNullable(categoryRepo.findByName(request.getCategory().getName()))
                .orElseGet(()->{
                    Category newCat = new Category(request.getCategory().getName());
                    return categoryRepo.save(newCat);
                });
        request.setCategory(category);
        return prodRepo.save(createProduct(request, category));
    }

    @Override
    public Product updateProduct(ProductUpdateRequest prod) {
        return null;
    }


    private Product createProduct(AddProduct request, Category category){
        return new Product(
                request.getName(),
                request.getBrand(),
                request.getPrice(),
                request.getInventory(),
                request.getDescription(),
                category
        );
    }

    @Override
    public Product getProductById(Long Id) throws productNotFoundException {
        return prodRepo.findById(Id).orElseThrow(() -> new productNotFoundException("Product not found with ID: " + Id));
    }

    @Override
    public void updateProd(Product prod) {

    }

    @Override
    public void deleteProdById(Long Id) {
        prodRepo.findById(Id).ifPresent(prodRepo::delete);

    }

    @Override
    public void deleteAllprod() {
        prodRepo.deleteAll();
    }


    @Override
    public List<Product> getAllProducts() {
        return prodRepo.findAll();
    }
}
