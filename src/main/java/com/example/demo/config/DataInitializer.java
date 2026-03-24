package com.example.demo.config;

import com.example.demo.entity.Course;
import com.example.demo.entity.Enrollment;
import com.example.demo.entity.Grade;
import com.example.demo.entity.Student;
import com.example.demo.entity.StudentStatus;
import com.example.demo.repository.CourseRepository;
import com.example.demo.repository.EnrollmentRepository;
import com.example.demo.repository.StudentRepository;
import java.time.LocalDate;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner seedData(StudentRepository studentRepository,
                               CourseRepository courseRepository,
                               EnrollmentRepository enrollmentRepository) {
        return args -> {
            if (studentRepository.count() > 0 || courseRepository.count() > 0) {
                return;
            }

            Student student1 = new Student();
            student1.setRollNo("CS2026-001");
            student1.setFirstName("Aarav");
            student1.setLastName("Sharma");
            student1.setEmail("aarav.sharma@example.com");
            student1.setPhone("+91-9876543210");
            student1.setDateOfBirth(LocalDate.of(2005, 5, 13));
            student1.setDepartment("Computer Science");
            student1.setSemester(2);
            student1.setStatus(StudentStatus.ACTIVE);

            Student student2 = new Student();
            student2.setRollNo("ME2026-014");
            student2.setFirstName("Diya");
            student2.setLastName("Patel");
            student2.setEmail("diya.patel@example.com");
            student2.setPhone("+91-9988776655");
            student2.setDateOfBirth(LocalDate.of(2004, 9, 2));
            student2.setDepartment("Mechanical Engineering");
            student2.setSemester(4);
            student2.setStatus(StudentStatus.ACTIVE);

            student1 = studentRepository.save(student1);
            student2 = studentRepository.save(student2);

            Course course1 = new Course();
            course1.setCode("CS201");
            course1.setTitle("Data Structures");
            course1.setCredits(4);
            course1.setDepartment("Computer Science");
            course1.setSemester(2);

            Course course2 = new Course();
            course2.setCode("ME305");
            course2.setTitle("Thermodynamics II");
            course2.setCredits(3);
            course2.setDepartment("Mechanical Engineering");
            course2.setSemester(4);

            course1 = courseRepository.save(course1);
            course2 = courseRepository.save(course2);

            Enrollment enrollment1 = new Enrollment();
            enrollment1.setStudent(student1);
            enrollment1.setCourse(course1);
            enrollment1.setEnrolledOn(LocalDate.now().minusMonths(2));
            enrollment1.setGrade(Grade.B);

            Enrollment enrollment2 = new Enrollment();
            enrollment2.setStudent(student2);
            enrollment2.setCourse(course2);
            enrollment2.setEnrolledOn(LocalDate.now().minusMonths(2));
            enrollment2.setGrade(Grade.A);

            enrollmentRepository.save(enrollment1);
            enrollmentRepository.save(enrollment2);
        };
    }
}
