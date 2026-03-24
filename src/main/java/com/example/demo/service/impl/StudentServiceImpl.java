package com.example.demo.service.impl;

import com.example.demo.dto.StudentRequest;
import com.example.demo.dto.StudentResponse;
import com.example.demo.entity.Student;
import com.example.demo.exception.BadRequestException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.StudentRepository;
import com.example.demo.service.StudentService;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public StudentResponse create(StudentRequest request) {
        if (studentRepository.existsByRollNoIgnoreCase(request.getRollNo())) {
            throw new BadRequestException("Roll number already exists: " + request.getRollNo());
        }
        if (studentRepository.existsByEmailIgnoreCase(request.getEmail())) {
            throw new BadRequestException("Email already exists: " + request.getEmail());
        }

        Student student = new Student();
        apply(student, request);
        return EntityMapper.toResponse(studentRepository.save(student));
    }

    @Override
    public List<StudentResponse> getAll() {
        return studentRepository.findAll().stream()
            .map(EntityMapper::toResponse)
            .toList();
    }

    @Override
    public StudentResponse getById(Long id) {
        return EntityMapper.toResponse(findEntity(id));
    }

    @Override
    public StudentResponse update(Long id, StudentRequest request) {
        Student student = findEntity(id);

        boolean rollTaken = studentRepository.findByRollNoIgnoreCase(request.getRollNo())
            .filter(existing -> !existing.getId().equals(id))
            .isPresent();
        if (rollTaken) {
            throw new BadRequestException("Roll number already exists: " + request.getRollNo());
        }

        boolean emailTaken = studentRepository.findAll().stream()
            .anyMatch(existing -> existing.getEmail().equalsIgnoreCase(request.getEmail()) && !existing.getId().equals(id));
        if (emailTaken) {
            throw new BadRequestException("Email already exists: " + request.getEmail());
        }

        apply(student, request);
        return EntityMapper.toResponse(studentRepository.save(student));
    }

    @Override
    public void delete(Long id) {
        Student student = findEntity(id);
        studentRepository.delete(student);
    }

    private Student findEntity(Long id) {
        return studentRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
    }

    private void apply(Student student, StudentRequest request) {
        student.setRollNo(request.getRollNo());
        student.setFirstName(request.getFirstName());
        student.setLastName(request.getLastName());
        student.setEmail(request.getEmail());
        student.setPhone(request.getPhone());
        student.setDateOfBirth(request.getDateOfBirth());
        student.setDepartment(request.getDepartment());
        student.setSemester(request.getSemester());
        student.setStatus(request.getStatus());
    }
}
