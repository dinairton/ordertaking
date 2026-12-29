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

    @Schema(description = "First name.", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "First name is required")
    private String firstName;

    @Schema(description = "Last name.", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "Last name is required")
    private String lastName;

    @Schema(description = "Contact telephone number.")
    private String phoneNumber;

    @Schema(description = "Email address.", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "Email address is required")
    @Email
    private String email;

    @Schema(description = "Installation address.", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "Installation address is required")
    private String installationAddress;

    @Schema(description = "Preferred installation date/time.", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "installation date/time is required")
    private LocalDateTime installationDate;

}
