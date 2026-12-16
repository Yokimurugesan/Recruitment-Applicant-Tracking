
package com.ats.auth.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(description = "User details returned to administrators")
public record AdminUserResponse(

        @Schema(description = "Unique user ID", example = "101")
        Long id,

        @Schema(description = "Full name", example = "Arun Kumar")
        String fullName,

        @Schema(description = "Registered email", example = "arun@example.com")
        String email,

        @Schema(description = "Whether the account is enabled", example = "true")
        boolean enabled,

        @Schema(description = "Account creation timestamp")
        LocalDateTime createdAt

) {
}
