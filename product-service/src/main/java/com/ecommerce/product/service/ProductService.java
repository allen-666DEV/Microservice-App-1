package com.ecommerce.product.service;

import com.ecommerce.product.exception.ProductNotFound;
import com.ecommerce.product.model.Product;
import com.ecommerce.product.model.ProductPatchReqDto;
import com.ecommerce.product.model.ProductReqDto;
import com.ecommerce.product.model.ProductResDto;
import com.ecommerce.product.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
    public ProductResDto save(ProductReqDto product){
        Product pro = new Product();

        pro.setName(product.getName());
        pro.setPrice(product.getPrice());
        pro.setCategory(product.getCategory());
        pro.setDescription(product.getDescription());

        Product p =  productRepository.save(pro);
        ProductResDto dto = new ProductResDto();
        dto.setId(p.getId());
        dto.setName(p.getName());
        dto.setPrice(p.getPrice());
        dto.setDescription(p.getDescription());
        return dto;
    }

    public List<ProductResDto> getAll(){
        List<Product> all = productRepository.findAll();
        List<ProductResDto> list = new ArrayList<>();

        for (var p: all){
            ProductResDto dto = new ProductResDto();
            dto.setId(p.getId());
            dto.setName(p.getName());
            dto.setPrice(p.getPrice());
            dto.setCategory(p.getCategory());
            dto.setDescription(p.getDescription());
            list.add(dto);
        }
        return list;
    }

    public ProductResDto getById(Long id){
        Product product = productRepository.findById(id).orElseThrow(() -> new ProductNotFound("product doesn't exists"));
        ProductResDto dto = new ProductResDto();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setPrice(product.getPrice());
        dto.setCategory(product.getCategory());
        dto.setDescription(product.getDescription());
        return dto;
    }

    public void deleteById(Long id){
        Product product = productRepository.findById(id).orElseThrow(() -> new ProductNotFound("product doesn't exists"));
        productRepository.deleteById(product.getId());
    }
    
    public ProductResDto updateProduct(Long id, ProductReqDto product){
        Product existing = productRepository.findById(id).orElseThrow(() -> new ProductNotFound("product doesn't exists"));
        existing.setName(product.getName());
        existing.setDescription(product.getDescription());
        existing.setPrice(product.getPrice());
        existing.setCategory(product.getCategory());
        Product p = productRepository.save(existing);

        ProductResDto dto = new ProductResDto();
        dto.setId(p.getId());
        dto.setName(p.getName());
        dto.setPrice(p.getPrice());
        dto.setCategory(p.getCategory());
        dto.setDescription(p.getDescription());
        return dto;
    }

    public ProductResDto patchProduct(Long id, ProductPatchReqDto product){
        Product existing = productRepository.findById(id).orElseThrow(() -> new ProductNotFound("product doesn't exists"));
        if (product.getName()!=null){
            existing.setName(product.getName());
        }
        if (product.getDescription()!=null){
            existing.setDescription(product.getDescription());
        }
        if (product.getPrice()!=null){
            existing.setPrice(product.getPrice());
        }
        if (product.getCategory()!=null){
            existing.setCategory(product.getCategory());
        }
        Product p = productRepository.save(existing);

        ProductResDto dto = new ProductResDto();
        dto.setId(p.getId());
        dto.setName(p.getName());
        dto.setPrice(p.getPrice());
        dto.setCategory(p.getCategory());
        dto.setDescription(p.getDescription());
        return dto;
    }
}
