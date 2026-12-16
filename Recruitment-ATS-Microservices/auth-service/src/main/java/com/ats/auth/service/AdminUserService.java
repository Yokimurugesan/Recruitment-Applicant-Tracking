
package com.ats.auth.service;

import com.ats.auth.dto.AdminUserResponse;
import com.ats.auth.entity.User;
import com.ats.auth.repository.UserRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

@Service
@Transactional(readOnly = true)
public class AdminUserService {

    private static final Set<String> ALLOWED_SORT_FIELDS = Set.of(
            "id",
            "fullName",
            "email",
            "createdAt",
            "updatedAt"
    );

    private static final int MAX_PAGE_SIZE = 100;

    private final UserRepository userRepository;

    public AdminUserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Page<AdminUserResponse> getAllUsers(Pageable pageable) {

        validatePageable(pageable);

        Sort validatedSort = validateSort(pageable.getSort());

        PageRequest validatedPageable = PageRequest.of(
                pageable.getPageNumber(),
                pageable.getPageSize(),
                validatedSort
        );

        Page<User> users = userRepository.findAll(validatedPageable);

        return users.map(this::convertToResponse);
    }

    private void validatePageable(Pageable pageable) {

        if (pageable.getPageNumber() < 0) {
            throw new IllegalArgumentException(
                    "Page number cannot be negative."
            );
        }

        if (pageable.getPageSize() <= 0) {
            throw new IllegalArgumentException(
                    "Page size must be greater than zero."
            );
        }

        if (pageable.getPageSize() > MAX_PAGE_SIZE) {
            throw new IllegalArgumentException(
                    "Page size cannot exceed " + MAX_PAGE_SIZE
            );
        }
    }

    private Sort validateSort(Sort sort) {

        for (Sort.Order order : sort) {

            String property = order.getProperty();

            if (!ALLOWED_SORT_FIELDS.contains(property)) {
                throw new IllegalArgumentException(
                        "Sorting by '" + property + "' is not allowed."
                );
            }
        }

        return sort;
    }

    private AdminUserResponse convertToResponse(User user) {

        return new AdminUserResponse(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.isEnabled(),
                user.getCreatedAt()
        );
    }
}
