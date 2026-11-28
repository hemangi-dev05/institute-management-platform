
package com.peakprosys.institute.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record StudentProfileRequest(

        @NotBlank(message = "Address is required")
        @Size(max = 255, message = "Address cannot exceed 255 characters")
        String address,

        @NotNull(message = "Date of birth is required")
        @Past(message = "Date of birth must be in the past")
        LocalDate dateOfBirth,

        @Size(max = 100, message = "Guardian name cannot exceed 100 characters")
        String guardianName,

        @NotBlank(message = "Emergency contact number is required")
        @Pattern(
                regexp = "^[0-9]{10}$",
                message = "Emergency contact number must contain 10 digits"
        )
        String emergencyContactNumber

) {}
