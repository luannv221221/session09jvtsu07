package com.ra.service;

import com.ra.exception.ConflictException;
import com.ra.model.Product;
import com.ra.model.dto.ProductRequestDTO;
import com.ra.model.dto.ProductResponseDTO;
import com.ra.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private UploadFileService uploadFileService;
    @Override
    public List<ProductResponseDTO> findAll() {
        List<Product>  products = productRepository.findAll();
        List<ProductResponseDTO> productResponseDTOS;
        productResponseDTOS = products.stream().map(product -> ProductResponseDTO.builder()
                .id(product.getId())
                .productName(product.getProductName())
                .productPrice(product.getProductPrice())
                .productImage(product.getProductImage())
                .productDescription(product.getProductDescription())
                .build()).toList();
        return productResponseDTOS;
    }

    @Override
    public ProductResponseDTO save(ProductRequestDTO productRequestDTO) {

        // check xem tên đã tồn tại hay chưa
        Product checkProductByProductName = productRepository.findByProductName(productRequestDTO.getProductName()).orElse(null);
        if (checkProductByProductName != null) {
            throw new ConflictException(productRequestDTO.getProductName()+"already exists");
        }
        // thuc hien upload file
        String productImage = "";
        if(productRequestDTO.getProductImage()!=null && !productRequestDTO.getProductImage().isEmpty()){
            productImage = uploadFileService.uploadFile(productRequestDTO.getProductImage());
        }
        // convert DTO -> Entity
        Product product = Product.builder()
                .productName(productRequestDTO.getProductName())
                .productPrice(productRequestDTO.getProductPrice())
                .productImage(productImage)
                .productDescription(productRequestDTO.getProductDescription())
                .build();
        Product productSaved = productRepository.save(product);
        return ProductResponseDTO.builder()
                .id(productSaved.getId())
                .productName(productSaved.getProductName())
                .productPrice(productSaved.getProductPrice())
                .productImage(productSaved.getProductImage())
                .productDescription(productSaved.getProductDescription())
                .build();
    }

    @Override
    public ProductResponseDTO findById(Long id) {
        return null;
    }

    @Override
    public void deleteById(Long id) {

    }
}
