package com.example.student_info_portal.service.impl;

import com.example.student_info_portal.dto.StudentDTO;
import com.example.student_info_portal.entity.Student;
import com.example.student_info_portal.exception.ResourceNotFoundException;
import com.example.student_info_portal.repository.StudentRepository;
import com.example.student_info_portal.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    @Autowired
    private final StudentRepository repository;
    private static final Logger log = LoggerFactory.getLogger(StudentServiceImpl.class);

    public StudentServiceImpl(StudentRepository repository) {
        this.repository = repository;
    }

    @Override
    public StudentDTO createStudent(StudentDTO dto) {
        log.info("Creating student with email={}", dto.getEmail());
        repository.findByEmail(dto.getEmail()).ifPresent(s -> {
            throw new IllegalArgumentException("Email already in use: " + dto.getEmail());
        });

        Student entity = new Student();
        entity.setName(dto.getName());
        entity.setEmail(dto.getEmail());
        entity.setCourse(dto.getCourse());

        Student saved = repository.save(entity);
        return mapToDTO(saved);
    }

    @Override
    public List<StudentDTO> getAllStudents() {
        return repository.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public StudentDTO getStudentById(Long id) {
        Student s = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
        return mapToDTO(s);
    }

    @Override
    public StudentDTO updateStudent(Long id, StudentDTO dto) {
        Student s = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));

        // If updating email, ensure uniqueness
        if (!s.getEmail().equals(dto.getEmail())) {
            repository.findByEmail(dto.getEmail()).ifPresent(existing -> {
                throw new IllegalArgumentException("Email already in use: " + dto.getEmail());
            });
        }

        s.setName(dto.getName());
        s.setEmail(dto.getEmail());
        s.setCourse(dto.getCourse());

        Student updated = repository.save(s);
        return mapToDTO(updated);
    }

    @Override
    public void deleteStudent(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Student not found with id: " + id);
        }
        repository.deleteById(id);
        log.info("Deleted student id={}", id);
    }

    private StudentDTO mapToDTO(Student s) {
        StudentDTO dto = new StudentDTO();
        dto.setId(s.getId());
        dto.setName(s.getName());
        dto.setEmail(s.getEmail());
        dto.setCourse(s.getCourse());
        return dto;
    }
}
