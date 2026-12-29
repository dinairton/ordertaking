package com.ordertaking.controller;

import com.ordertaking.dto.OrderDto;
import com.ordertaking.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value="/api/order-taking")
@RequiredArgsConstructor
public class OrderController {

    private static final Logger logger = LoggerFactory.getLogger(OrderController.class);

    private final OrderService orderService;

    @PostMapping(value="/create")
    public ResponseEntity<OrderDto> create(@Valid @RequestBody OrderDto dto) {
        logger.info("Creating order taking....");
        return ResponseEntity.ok(orderService.create(dto));
    }

}
