
package com.peakprosys.institute.service;

import com.peakprosys.institute.dto.request.StudentProfileRequest;
import com.peakprosys.institute.dto.response.StudentProfileResponse;

public interface StudentProfileService {

    StudentProfileResponse createProfile(
            Long studentId,
            StudentProfileRequest request
    );

    StudentProfileResponse getProfile(Long studentId);

    StudentProfileResponse updateProfile(
            Long studentId,
            StudentProfileRequest request
    );
}
