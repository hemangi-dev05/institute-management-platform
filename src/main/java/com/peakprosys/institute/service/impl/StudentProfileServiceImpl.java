
package com.peakprosys.institute.service.impl;

import com.peakprosys.institute.dto.request.StudentProfileRequest;
import com.peakprosys.institute.dto.response.StudentProfileResponse;
import com.peakprosys.institute.entity.Student;
import com.peakprosys.institute.entity.StudentProfile;
import com.peakprosys.institute.exception.StudentNotFoundException;
import com.peakprosys.institute.exception.StudentProfileNotFoundException;
import com.peakprosys.institute.repository.StudentProfileRepository;
import com.peakprosys.institute.repository.StudentRepository;
import com.peakprosys.institute.service.StudentProfileService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class StudentProfileServiceImpl implements StudentProfileService {

    private final StudentProfileRepository studentProfileRepository;
    private final StudentRepository studentRepository;

    public StudentProfileServiceImpl(
            StudentProfileRepository studentProfileRepository,
            StudentRepository studentRepository) {
        this.studentProfileRepository = studentProfileRepository;
        this.studentRepository = studentRepository;
    }

    @Override
    public StudentProfileResponse createProfile(
            Long studentId,
            StudentProfileRequest request) {

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new StudentNotFoundException(studentId));

        if (studentProfileRepository.existsByStudentStudentId(studentId)) {
            throw new IllegalArgumentException(
                    "A profile already exists for student ID: " + studentId
            );
        }

        StudentProfile profile = new StudentProfile(
                request.address(),
                request.dateOfBirth(),
                request.guardianName(),
                request.emergencyContactNumber(),
                student
        );

        StudentProfile savedProfile = studentProfileRepository.save(profile);

        return mapToResponse(savedProfile);
    }

    @Override
    @Transactional(readOnly = true)
    public StudentProfileResponse getProfile(Long studentId) {

        StudentProfile profile = studentProfileRepository
                .findByStudentStudentId(studentId)
                .orElseThrow(() -> new StudentProfileNotFoundException(studentId));

        return mapToResponse(profile);
    }

    @Override
    public StudentProfileResponse updateProfile(
            Long studentId,
            StudentProfileRequest request) {

        StudentProfile profile = studentProfileRepository
                .findByStudentStudentId(studentId)
                .orElseThrow(() -> new StudentProfileNotFoundException(studentId));

        profile.setAddress(request.address());
        profile.setDateOfBirth(request.dateOfBirth());
        profile.setGuardianName(request.guardianName());
        profile.setEmergencyContactNumber(request.emergencyContactNumber());

        StudentProfile updatedProfile = studentProfileRepository.save(profile);

        return mapToResponse(updatedProfile);
    }

    private StudentProfileResponse mapToResponse(StudentProfile profile) {

        return new StudentProfileResponse(
                profile.getProfileId(),
                profile.getStudent().getStudentId(),
                profile.getAddress(),
                profile.getDateOfBirth(),
                profile.getGuardianName(),
                profile.getEmergencyContactNumber()
        );
    }
}
