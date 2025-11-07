
package com.example.demo.service;

import com.example.demo.dto.ProductDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IProductService {
    Page<ProductDTO> findAll(Pageable pageable);
    ProductDTO findById(Long id);
    ProductDTO save(ProductDTO dto);
    void deleteById(Long id);
}
