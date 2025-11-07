
package com.example.demo.service.impl;

import com.example.demo.dto.ProductDTO;
import com.example.demo.entity.Category;
import com.example.demo.entity.Product;
import com.example.demo.repository.CategoryRepository;
import com.example.demo.repository.ProductRepository;
import com.example.demo.service.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ProductService implements IProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public Page<ProductDTO> findAll(Pageable pageable) {
        return productRepository.findAll(pageable).map(this::toDTO);
    }

    @Override
    public ProductDTO findById(Long id) {
        return productRepository.findById(id).map(this::toDTO).orElse(null);
    }

    @Override
    public ProductDTO save(ProductDTO dto) {
        Product p = dto.getId() == null ? new Product() : productRepository.findById(dto.getId()).orElse(new Product());
        p.setName(dto.getName());
        p.setPrice(dto.getPrice());
        p.setQuantity(dto.getQuantity());
        p.setSku(dto.getSku());
        p.setUnit(dto.getUnit());
        p.setDescription(dto.getDescription());
        Category cat = categoryRepository.findById(dto.getCategoryId()).orElse(null);
        p.setCategory(cat);
        if (p.getCreatedAt() == null) p.setCreatedAt(LocalDateTime.now());
        p.setUpdatedAt(LocalDateTime.now());
        productRepository.save(p);
        return toDTO(p);
    }

    @Override
    public void deleteById(Long id) {
        productRepository.deleteById(id);
    }

    private ProductDTO toDTO(Product p) {
    ProductDTO dto = new ProductDTO();
    dto.setId(p.getId());
    dto.setName(p.getName());
    dto.setPrice(p.getPrice());
    dto.setQuantity(p.getQuantity());
    dto.setSku(p.getSku());
    dto.setUnit(p.getUnit());
    dto.setDescription(p.getDescription());
    dto.setCategoryId(p.getCategory() != null ? p.getCategory().getId() : null);
    dto.setCategoryName(p.getCategory() != null ? p.getCategory().getName() : null); 
    dto.setCreatedAt(p.getCreatedAt());
    dto.setUpdatedAt(p.getUpdatedAt());
    return dto;
}
}
