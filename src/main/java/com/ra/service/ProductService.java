package com.ra.service;

import com.ra.model.dto.ProductRequestDTO;
import com.ra.model.dto.ProductResponseDTO;

import java.util.List;

public interface ProductService {
    List<ProductResponseDTO> findAll();
    ProductResponseDTO save(ProductRequestDTO productRequestDTO);
    ProductResponseDTO findById(Long id);
    void deleteById(Long id);
}
