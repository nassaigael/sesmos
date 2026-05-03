package com.sesmos.hff.dto.request;

import com.sesmos.hff.entity.enums.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserRequest {

        @NotBlank(message = "Le nom est requis")
        private String name;

        @NotBlank(message = "L'email est requis")
        @Email(message = "Format d'email invalide")
        private String email;

        @NotBlank(message = "Le mot de passe est requis")
        private String password;

        @NotNull(message = "Le rôle est requis")
        private Role role;

        private String imageUrl;
}