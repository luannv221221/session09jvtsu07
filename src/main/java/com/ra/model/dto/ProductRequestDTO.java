package com.ra.model.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.springframework.web.multipart.MultipartFile;
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class ProductRequestDTO {
    @NotBlank(message = "Tên sản phẩm không rỗng")
    private String productName;
    @NotNull(message = "Giá sản phẩm không được để rỗng")
    @Min(value = 1,message = "Giá sản phẩm phải lớn hơn 0")
    private Double productPrice;
    private MultipartFile productImage;
    private String productDescription;
}
