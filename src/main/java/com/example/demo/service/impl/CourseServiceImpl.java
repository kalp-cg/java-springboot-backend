package com.example.demo.service.impl;

import com.example.demo.dto.CourseRequest;
import com.example.demo.dto.CourseResponse;
import com.example.demo.entity.Course;
import com.example.demo.exception.BadRequestException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.CourseRepository;
import com.example.demo.service.CourseService;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;

    public CourseServiceImpl(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public CourseResponse create(CourseRequest request) {
        if (courseRepository.existsByCodeIgnoreCase(request.getCode())) {
            throw new BadRequestException("Course code already exists: " + request.getCode());
        }

        Course course = new Course();
        apply(course, request);
        return EntityMapper.toResponse(courseRepository.save(course));
    }

    @Override
    public List<CourseResponse> getAll() {
        return courseRepository.findAll().stream()
            .map(EntityMapper::toResponse)
            .toList();
    }

    @Override
    public CourseResponse getById(Long id) {
        return EntityMapper.toResponse(findEntity(id));
    }

    @Override
    public CourseResponse update(Long id, CourseRequest request) {
        Course course = findEntity(id);

        boolean codeTaken = courseRepository.findAll().stream()
            .anyMatch(existing -> existing.getCode().equalsIgnoreCase(request.getCode()) && !existing.getId().equals(id));
        if (codeTaken) {
            throw new BadRequestException("Course code already exists: " + request.getCode());
        }

        apply(course, request);
        return EntityMapper.toResponse(courseRepository.save(course));
    }

    @Override
    public void delete(Long id) {
        Course course = findEntity(id);
        courseRepository.delete(course);
    }

    private Course findEntity(Long id) {
        return courseRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + id));
    }

    private void apply(Course course, CourseRequest request) {
        course.setCode(request.getCode());
        course.setTitle(request.getTitle());
        course.setCredits(request.getCredits());
        course.setDepartment(request.getDepartment());
        course.setSemester(request.getSemester());
    }
}
