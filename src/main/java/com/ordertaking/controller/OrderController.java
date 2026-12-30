package com.ordertaking.controller;

import com.ordertaking.dto.OrderDto;
import com.ordertaking.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value="/api/order-taking")
@RequiredArgsConstructor
@Slf4j
public class OrderController {

    private final OrderService orderService;

    @PostMapping(value="/create")
    public ResponseEntity<OrderDto> create(@Valid @RequestBody OrderDto dto) {
        log.info("Creating order....");
        return ResponseEntity.ok(orderService.create(dto));
    }

}
