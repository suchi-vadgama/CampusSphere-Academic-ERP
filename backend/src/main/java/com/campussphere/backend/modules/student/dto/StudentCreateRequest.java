
package com.campussphere.backend.modules.student.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record StudentCreateRequest(

        @NotBlank
        @Size(max = 30)
        String rollNumber,

        @NotBlank
        @Size(max = 150)
        String name,

        @NotBlank
        @Email
        @Size(max = 150)
        String email,

        @Size(max = 20)
        String contactNumber,

        String photographPath,

        @NotNull
        Long domainId
) {
}
