
package com.ats.auth.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Response returned after successful refresh-token rotation")
public record TokenRefreshResponse(

        @Schema(
                description = "New JWT access token",
                example = "eyJhbGciOiJIUzI1NiJ9..."
        )
        String token,

        @Schema(
                description = "New refresh token replacing the previous refresh token",
                example = "new-secure-refresh-token-value"
        )
        String refreshToken,

        @Schema(
                description = "Token refresh result message",
                example = "Tokens refreshed successfully"
        )
        String message

) {
}
