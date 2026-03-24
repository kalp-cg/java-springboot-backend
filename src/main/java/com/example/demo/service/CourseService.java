package com.example.demo.service;

import com.example.demo.dto.CourseRequest;
import com.example.demo.dto.CourseResponse;
import java.util.List;

public interface CourseService {

    CourseResponse create(CourseRequest request);

    List<CourseResponse> getAll();

    CourseResponse getById(Long id);

    CourseResponse update(Long id, CourseRequest request);

    void delete(Long id);
}
