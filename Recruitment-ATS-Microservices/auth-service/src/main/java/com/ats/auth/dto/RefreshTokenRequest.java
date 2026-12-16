
package com.ats.auth.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import jakarta.validation.constraints.NotBlank;

@Schema(description = "Request payload containing a refresh token")
public record RefreshTokenRequest(

        @Schema(
                description = "Refresh token issued during login or token refresh",
                example = "paste-your-refresh-token-here",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotBlank(message = "Refresh token is required")
        String refreshToken

) {
}
