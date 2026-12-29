package com.ordertaking.dto;


import io.swagger.v3.oas.annotations.media.Schema;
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
