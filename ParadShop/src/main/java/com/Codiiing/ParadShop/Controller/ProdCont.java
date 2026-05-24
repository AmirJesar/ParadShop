package com.Codiiing.ParadShop.Controller;

import com.Codiiing.ParadShop.Model.Product;
import com.Codiiing.ParadShop.Service.prodServ.prodService;
import com.Codiiing.ParadShop.prodcutDTO.prodDto;
import com.Codiiing.ParadShop.request.AddProduct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product")
public class ProdCont {

    @Autowired
    private prodService service;



    @PostMapping
//    public ResponseEntity<prodDto> addProduct(@RequestBody AddProduct prod) {
//        try {
//            // Call service to add the product, which will return a ProductDTO
//            prodDto savedProdDTO = service.addProduct(prod);
//
//            // Return the ProductDTO in the response
//            return new ResponseEntity<>(savedProdDTO, HttpStatus.CREATED);
//        } catch (Exception e) {
//            // Return a response with an internal server error if something goes wrong
//            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
//        }
//    }

    public ResponseEntity<Product> addProduct(@RequestBody AddProduct prod) {
        try {
            Product savedProd = service.addProduct((prod));
            return new ResponseEntity<>(savedProd, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long Id) throws Exception {
        return service.getProductById(Id);
    }

    public void updateProd(Product prod) {

    }

    @DeleteMapping("/{id}")
    public void deleteProdById(@PathVariable Long id) {
        service.deleteProdById(id);
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return service.getAllProducts();
    }

}
