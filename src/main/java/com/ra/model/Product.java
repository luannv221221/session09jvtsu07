package com.ra.model;

import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Entity
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_id")
    private Long id;
    @Column(name = "product_name",length = 150,unique = true,nullable = false)
    private String productName;
    @Column(name = "product_price",nullable = false)
    private Double productPrice;
    @Column(name = "product_image")
    private String productImage;
    @Column(name = "product_description")
    private String productDescription;
}
