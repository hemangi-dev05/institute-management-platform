
package com.peakprosys.institute.exception;

public class StudentProfileNotFoundException extends RuntimeException {

    public StudentProfileNotFoundException(Long studentId) {
        super("Student profile not found for student ID: " + studentId);
    }
}
