package com.ordertaking.dto;


import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductDto {

    @NotNull(message = "Product name is required")
    private ProductNameEnum productName;

    @NotNull(message = "Package name is required")
    private PackageNameEnum packageName;

}
