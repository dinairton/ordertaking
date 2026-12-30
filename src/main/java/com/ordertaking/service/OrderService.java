package com.ordertaking.service;

import com.ordertaking.config.RabbitMqConfig;
import com.ordertaking.controller.BusinessException;
import com.ordertaking.dto.OrderDto;
import com.ordertaking.dto.ProductDto;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final RabbitTemplate rabbitTemplate;

    public OrderDto create(OrderDto dto) {

        for (ProductDto product : dto.getProducts()) {
            if (!product.getPackageName().name().contains(product.getProductName().name())) {
                throw new BusinessException("Invalid product.");
            }
        }

        dto.setOrderId(UUID.randomUUID());
        dto.setCreatedOn(LocalDateTime.now());
        dto.getClient().setClientId(UUID.randomUUID());

        sendMessage(dto);

        return dto;
    }

    private void sendMessage(OrderDto dto) {
        rabbitTemplate.convertAndSend(
                RabbitMqConfig.EXCHANGE,
                RabbitMqConfig.ROUTING_KEY,
                dto
        );
    }

}
