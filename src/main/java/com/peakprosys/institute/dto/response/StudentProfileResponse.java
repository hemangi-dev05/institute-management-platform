
package com.peakprosys.institute.dto.response;

import java.time.LocalDate;

public record StudentProfileResponse(
        Long profileId,
        Long studentId,
        String address,
        LocalDate dateOfBirth,
        String guardianName,
        String emergencyContactNumber
) {}
