package com.ordertaking.dto;


import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderDto {

    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private UUID orderId;

    @NotNull(message = "Client is required")
    @Valid
    private ClientDto client;

    @NotNull(message = "Products is required")
    @NotEmpty
    @Valid
    private List<ProductDto> products;

    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdOn;


}
