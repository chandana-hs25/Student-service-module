package com.example.placement.controller;

import com.example.placement.entity.Certificate;
import com.example.placement.entity.Student;
import com.example.placement.service.IStudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private IStudentService service;

    @GetMapping
    public ResponseEntity<List<Student>> listAll() {
        return ResponseEntity.ok(service.listAll());
    }

    @PostMapping
    public ResponseEntity<Student> addStudent(@RequestBody Student student) {
        Student saved = service.addStudent(student);
        return ResponseEntity.created(URI.create("/api/students/" + saved.getId())).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable Long id, @RequestBody Student student) {
        if (!service.searchStudentById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        student.setId(id);
        Student updated = service.updateStudent(student);
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getById(@PathVariable Long id) {
        return service.searchStudentById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/by-hall/{hallTicketNo}")
    public ResponseEntity<Student> getByHallTicket(@PathVariable Long hallTicketNo) {
        return service.searchStudentByHallTicket(hallTicketNo)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/{id}/certificate")
    public ResponseEntity<?> addCertificate(@PathVariable Long id, @RequestBody Certificate certificate) {
        try {
            Certificate added = service.addCertificate(id, certificate);
            return ResponseEntity.ok(added);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }

    @PutMapping("/certificate/{certId}")
    public ResponseEntity<?> updateCertificate(@PathVariable Long certId, @RequestBody Certificate certificate) {
        try {
            Certificate updated = service.updateCertificate(certId, certificate);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable Long id) {
        boolean deleted = service.deleteStudent(id);
        if (deleted) return ResponseEntity.noContent().build();
        return ResponseEntity.notFound().build();
    }
}
