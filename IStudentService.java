package com.example.placement.service;

import com.example.placement.entity.Certificate;
import com.example.placement.entity.Student;

import java.util.List;
import java.util.Optional;

public interface IStudentService {
    Student addStudent(Student student);
    Student updateStudent(Student student);
    Optional<Student> searchStudentById(Long id);
    Optional<Student> searchStudentByHallTicket(Long ticketNo);
    Certificate addCertificate(Long studentId, Certificate certificate);
    Certificate updateCertificate(Long certificateId, Certificate certificate);
    boolean deleteStudent(Long id);
    List<Student> listAll();
}
