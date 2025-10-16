package com.example.placement.service;

import com.example.placement.entity.Certificate;
import com.example.placement.entity.Student;
import com.example.placement.repository.CertificateRepository;
import com.example.placement.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class StudentServiceImpl implements IStudentService {

    @Autowired
    private StudentRepository studentRepo;

    @Autowired
    private CertificateRepository certificateRepo;

    @Override
    public Student addStudent(Student student) {
        return studentRepo.save(student);
    }

    @Override
    public Student updateStudent(Student student) {
        if (student.getId() == null) {
            throw new IllegalArgumentException("Student id is required for update");
        }
        return studentRepo.save(student);
    }

    @Override
    public Optional<Student> searchStudentById(Long id) {
        return studentRepo.findById(id);
    }

    @Override
    public Optional<Student> searchStudentByHallTicket(Long ticketNo) {
        return studentRepo.findByHallTicketNo(ticketNo);
    }

    @Override
    public Certificate addCertificate(Long studentId, Certificate certificate) {
        Student s = studentRepo.findById(studentId)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with id: " + studentId));
        s.setCertificate(certificate);
        studentRepo.save(s);
        return certificate;
    }

    @Override
    public Certificate updateCertificate(Long certificateId, Certificate certificate) {
        Certificate existing = certificateRepo.findById(certificateId)
                .orElseThrow(() -> new IllegalArgumentException("Certificate not found with id: " + certificateId));
        existing.setCertificateName(certificate.getCertificateName());
        existing.setIssuingAuthority(certificate.getIssuingAuthority());
        existing.setGradeOrRemarks(certificate.getGradeOrRemarks());
        return certificateRepo.save(existing);
    }

    @Override
    public boolean deleteStudent(Long id) {
        if (!studentRepo.existsById(id)) return false;
        studentRepo.deleteById(id);
        return true;
    }

    @Override
    public List<Student> listAll() {
        return studentRepo.findAll();
    }
}
