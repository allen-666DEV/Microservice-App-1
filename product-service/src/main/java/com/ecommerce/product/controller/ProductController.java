package com.ecommerce.product.controller;

import com.ecommerce.product.model.Product;
import com.ecommerce.product.model.ProductPatchReqDto;
import com.ecommerce.product.model.ProductReqDto;
import com.ecommerce.product.model.ProductResDto;
import com.ecommerce.product.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/products")
    public List<ProductResDto> findAll(){
        return productService.getAll();
    }

    @PostMapping("/products")
    public ResponseEntity<ProductResDto> saveProduct(@Valid @RequestBody ProductReqDto product){
        return new ResponseEntity<>(productService.save(product), HttpStatus.CREATED);
    }

    @GetMapping("/products/{id}")
    public ResponseEntity<ProductResDto> getById(@PathVariable Long id){
        return ResponseEntity.ok(productService.getById(id));
    }

    @PutMapping("/products/{id}")
    public ResponseEntity<ProductResDto> updateProduct(@PathVariable Long id, @Valid @RequestBody ProductReqDto product){
        return ResponseEntity.ok(productService.updateProduct(id, product));
    }

    @PatchMapping("/products/{id}")
    public ResponseEntity<ProductResDto> patchProduct(@PathVariable Long id, @Valid @RequestBody ProductPatchReqDto product){
        return ResponseEntity.ok(productService.patchProduct(id, product));
    }

    @DeleteMapping("/products/{id}")
    public ResponseEntity<String> deleteById(@PathVariable Long id){
        productService.deleteById(id);
        return ResponseEntity.ok("product has deleted");
    }
}
