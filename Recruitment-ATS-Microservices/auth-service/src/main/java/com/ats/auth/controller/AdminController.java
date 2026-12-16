
package com.ats.auth.controller;

import com.ats.auth.dto.AdminUserResponse;
import com.ats.auth.service.AdminUserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

import org.springdoc.core.annotations.ParameterObject;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
@Tag(
        name = "Admin",
        description = "Administrator management APIs"
)
@SecurityRequirement(name = "bearerAuth")
public class AdminController {

    private final AdminUserService adminUserService;

    public AdminController(AdminUserService adminUserService) {
        this.adminUserService = adminUserService;
    }

    // ADMIN ACCESS CHECK
    @GetMapping("/test")
    @Operation(
            summary = "Admin access check",
            description = "Checks whether the authenticated user has administrator access."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Admin access granted"),
            @ApiResponse(responseCode = "401", description = "Authentication required"),
            @ApiResponse(responseCode = "403", description = "Admin role required")
    })
    public ResponseEntity<String> adminTest() {

        return ResponseEntity.ok(
                "Welcome Admin! Access granted."
        );
    }

    // GET ALL USERS WITH PAGINATION AND SORTING
    @GetMapping("/users")
    @Operation(
            summary = "Get all users",
            description = """
                    Returns a paginated and sortable list of registered users.

                    Pagination:
                    - Default page: 0
                    - Default page size: 10
                    - Maximum page size: 100

                    Allowed sorting fields:
                    - id
                    - fullName
                    - email
                    - createdAt
                    - updatedAt

                    Example:
                    /api/admin/users?page=0&size=10&sort=createdAt,desc
                    """
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Users retrieved successfully"),
            @ApiResponse(responseCode = "401", description = "Authentication required"),
            @ApiResponse(responseCode = "403", description = "Admin role required"),
            @ApiResponse(responseCode = "409", description = "Invalid pagination or sorting parameters")
    })
    public ResponseEntity<Page<AdminUserResponse>> getAllUsers(

            @ParameterObject
            @PageableDefault(
                    page = 0,
                    size = 10,
                    sort = "createdAt",
                    direction = Sort.Direction.DESC
            )
            Pageable pageable) {

        return ResponseEntity.ok(
                adminUserService.getAllUsers(pageable)
        );
    }
}
