
package com.peakprosys.institute.controller;

import com.peakprosys.institute.dto.request.StudentProfileRequest;
import com.peakprosys.institute.dto.response.StudentProfileResponse;
import com.peakprosys.institute.service.StudentProfileService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students/{studentId}/profile")
public class StudentProfileController {

    private final StudentProfileService studentProfileService;

    public StudentProfileController(
            StudentProfileService studentProfileService) {
        this.studentProfileService = studentProfileService;
    }

    @PostMapping
    public ResponseEntity<StudentProfileResponse> createProfile(
            @PathVariable Long studentId,
            @Valid @RequestBody StudentProfileRequest request) {

        StudentProfileResponse response =
                studentProfileService.createProfile(studentId, request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<StudentProfileResponse> getProfile(
            @PathVariable Long studentId) {

        return ResponseEntity.ok(
                studentProfileService.getProfile(studentId)
        );
    }

    @PutMapping
    public ResponseEntity<StudentProfileResponse> updateProfile(
            @PathVariable Long studentId,
            @Valid @RequestBody StudentProfileRequest request) {

        return ResponseEntity.ok(
                studentProfileService.updateProfile(studentId, request)
        );
    }
}
