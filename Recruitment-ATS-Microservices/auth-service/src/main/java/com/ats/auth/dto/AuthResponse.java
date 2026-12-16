
package com.ats.auth.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Response returned after candidate registration or successful login")
public record AuthResponse(

        @Schema(
                description = "Unique user ID",
                example = "101"
        )
        Long userId,

        @Schema(
                description = "Full name of the user",
                example = "Arun Kumar"
        )
        String fullName,

        @Schema(
                description = "Registered email address",
                example = "arun@example.com"
        )
        String email,

        @Schema(
                description = "JWT access token used to authenticate API requests",
                example = "eyJhbGciOiJIUzI1NiJ9..."
        )
        String token,

        @Schema(
                description = "Refresh token used to obtain a new access token",
                example = "secure-refresh-token-value"
        )
        String refreshToken,

        @Schema(
                description = "Result message",
                example = "Login successful"
        )
        String message

) {
}
