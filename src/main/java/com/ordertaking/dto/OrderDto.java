package com.ordertaking.dto;


import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderDto {

    private UUID orderId;

    @NotNull
    private ClientDto client;

    private LocalDateTime createdOn;


}
