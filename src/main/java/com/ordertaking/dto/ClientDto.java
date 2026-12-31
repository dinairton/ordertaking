package com.ordertaking.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ClientDto {

    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private UUID clientId;

    @NotBlank(message = "First name is required")
    private String firstName;

    @NotBlank(message = "Last name is required")
    private String lastName;

    @Schema(description = "Contact telephone number.")
    private String phoneNumber;

    @NotBlank(message = "Email address is required")
    @Email
    private String email;

    @NotBlank(message = "Installation address is required")
    private String installationAddress;

    @NotNull(message = "installation date/time is required")
    private LocalDateTime installationDate;

}
