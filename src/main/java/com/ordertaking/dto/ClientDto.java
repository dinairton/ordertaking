package com.ordertaking.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ClientDto {

    @Schema(description = "First name.", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank
    private String firstName;

    @Schema(description = "Last name.", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank
    private String lastName;

    @Schema(description = "Contact telephone number.")
    private String phoneNumber;

    @Schema(description = "Email address.", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank
    @Email
    private String email;

    @Schema(description = "Installation address.", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank
    private String installationAddress;

    @Schema(description = "Preferred installation date/time.", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull
    private LocalDateTime installationDate;

    @NotNull
    @NotEmpty
    private List<ProductDto> products;

}
