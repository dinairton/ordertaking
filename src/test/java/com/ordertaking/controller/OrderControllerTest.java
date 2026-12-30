package com.ordertaking.controller;

import com.ordertaking.dto.*;
import com.ordertaking.service.OrderService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.shaded.com.fasterxml.jackson.databind.ObjectMapper;

import java.util.ArrayList;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(OrderController.class)
public class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private OrderService service;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void create() throws Exception {
        OrderDto dto = createDto();

        when(service.create(any())).thenReturn(OrderDto.builder()
                .build());

        mockMvc.perform(post("/api/order-taking/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk());
    }

    private OrderDto createDto() {
        OrderDto dto = new OrderDto();

        ProductDto productDto = new ProductDto();
        productDto.setProductName(ProductNameEnum.Internet);
        productDto.setPackageName(PackageNameEnum.Internet_1Gbps);
        dto.setProducts(new ArrayList<>());
        dto.setClient(new ClientDto());
        dto.getProducts().add(productDto);

        return dto;
    }

}
