package com.ordertaking.dto;


import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductDto {

    @NotNull
    private ProductNameEnum productName;

    @NotNull
    private PackageNameEnum packageName;


}
