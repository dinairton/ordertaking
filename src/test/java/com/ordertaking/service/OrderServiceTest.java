package com.ordertaking.service;

import com.ordertaking.controller.BusinessException;
import com.ordertaking.dto.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.rabbitmq.RabbitMQContainer;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Testcontainers
public class OrderServiceTest {

    @Container
    static RabbitMQContainer rabbitMQ =
            new RabbitMQContainer("rabbitmq:3.13-management");

    @DynamicPropertySource
    static void configureRabbitMQ(
            DynamicPropertyRegistry registry) {

        registry.add("spring.rabbitmq.host",
                rabbitMQ::getHost);

        registry.add("spring.rabbitmq.port",
                rabbitMQ::getAmqpPort);

        registry.add("spring.rabbitmq.username",
                rabbitMQ::getAdminUsername);

        registry.add("spring.rabbitmq.password",
                rabbitMQ::getAdminPassword);
    }

    @Autowired
    private OrderService service;

    @Test
    void createOrder() {
        OrderDto dto = createDto(PackageNameEnum.Internet_1Gbps);

        dto = service.create(dto);

        assertNotNull(dto.getOrderId());
    }

    @Test
    void createOrderWithInvalidProduct() {
        OrderDto dto = createDto(PackageNameEnum.Mobile_Postpaid);

        BusinessException exception = assertThrows(
                BusinessException.class,
                () -> service.create(dto)
        );

        assertEquals("Invalid product.",  exception.getMessage());
    }

    private OrderDto createDto(PackageNameEnum packageNameEnum) {
        OrderDto dto = new OrderDto();

        ProductDto productDto = new ProductDto();
        productDto.setProductName(ProductNameEnum.Internet);
        productDto.setPackageName(packageNameEnum);
        dto.setProducts(new ArrayList<>());
        dto.setClient(new ClientDto());
        dto.getProducts().add(productDto);

        return dto;
    }
}
