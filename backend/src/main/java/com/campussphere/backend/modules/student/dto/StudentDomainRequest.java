package com.campussphere.backend.modules.student.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record StudentDomainRequest(

        @NotBlank
        @Size(max = 100)
        String domainName,

        @NotNull
        @Positive
        Integer capacity,

        @NotBlank
        @Size(max = 255)
        String qualification
) {}