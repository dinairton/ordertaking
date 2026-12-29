package com.ordertaking;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@OpenAPIDefinition(
        info = @Info(
                title = "Order Taking API",
                version = "0.0.1-SNAPSHOT",
                description = "Order Taking Project"
        )
)
@SpringBootApplication
public class OrderTakingApplication {

    public static void main(String[] args) {
        SpringApplication.run(OrderTakingApplication.class, args);
    }

}
