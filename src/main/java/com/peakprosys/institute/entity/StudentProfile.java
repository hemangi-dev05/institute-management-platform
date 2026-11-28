
package com.peakprosys.institute.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(
        name = "student_profiles",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_student_profile_student",
                        columnNames = "student_id"
                )
        }
)
public class StudentProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long profileId;

    @Column(nullable = false, length = 255)
    private String address;

    @Column(nullable = false)
    private LocalDate dateOfBirth;

    @Column(length = 100)
    private String guardianName;

    @Column(nullable = false, length = 10)
    private String emergencyContactNumber;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "student_id",
            nullable = false,
            unique = true,
            foreignKey = @ForeignKey(name = "fk_student_profile_student")
    )
    private Student student;

    public StudentProfile() {
    }

    public StudentProfile(
            String address,
            LocalDate dateOfBirth,
            String guardianName,
            String emergencyContactNumber,
            Student student) {
        this.address = address;
        this.dateOfBirth = dateOfBirth;
        this.guardianName = guardianName;
        this.emergencyContactNumber = emergencyContactNumber;
        this.student = student;
    }

    public Long getProfileId() {
        return profileId;
    }

    public void setProfileId(Long profileId) {
        this.profileId = profileId;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getGuardianName() {
        return guardianName;
    }

    public void setGuardianName(String guardianName) {
        this.guardianName = guardianName;
    }

    public String getEmergencyContactNumber() {
        return emergencyContactNumber;
    }

    public void setEmergencyContactNumber(String emergencyContactNumber) {
        this.emergencyContactNumber = emergencyContactNumber;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }
}
