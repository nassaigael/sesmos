package com.sesmos.hff.dto.response;

import com.sesmos.hff.entity.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {
    private String id;
    private String name;
    private String email;
    private Role role;
    private String imageUrl;
    private boolean accountNonLocked;
    private LocalDateTime createdAt;
}