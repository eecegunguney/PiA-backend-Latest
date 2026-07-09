package com.pia.inventory.dto.response;

import com.pia.inventory.enums.Role;

public record AppUserResponse(
        Long userId,
        String firstName,
        String lastName,
        String email,
        String username,
        Role role
) {}
