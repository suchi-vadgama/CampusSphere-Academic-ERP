
package com.campussphere.backend.modules.student.dto;

public record StudentResponse(
        Long studentId,
        String rollNumber,
        String name,
        String email,
        String contactNumber,
        String photographPath,
        Long domainId
) {
}
