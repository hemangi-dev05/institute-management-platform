
package com.peakprosys.institute.repository;

import com.peakprosys.institute.entity.StudentProfile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StudentProfileRepository
        extends JpaRepository<StudentProfile, Long> {

    Optional<StudentProfile> findByStudentStudentId(Long studentId);

    boolean existsByStudentStudentId(Long studentId);
}
