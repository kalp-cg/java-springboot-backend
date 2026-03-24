package com.example.demo.web;

import com.example.demo.dto.AttendanceRequest;
import com.example.demo.dto.AttendanceResponse;
import com.example.demo.dto.CourseRequest;
import com.example.demo.dto.CourseResponse;
import com.example.demo.dto.DashboardResponse;
import com.example.demo.dto.EnrollmentGradeRequest;
import com.example.demo.dto.EnrollmentRequest;
import com.example.demo.dto.EnrollmentResponse;
import com.example.demo.dto.FeePaymentRequest;
import com.example.demo.dto.FeePaymentResponse;
import com.example.demo.dto.StudentRequest;
import com.example.demo.dto.StudentResponse;
import com.example.demo.entity.AttendanceStatus;
import com.example.demo.entity.Grade;
import com.example.demo.entity.PaymentMode;
import com.example.demo.entity.PaymentStatus;
import com.example.demo.entity.StudentStatus;
import com.example.demo.exception.BadRequestException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.service.AttendanceService;
import com.example.demo.service.CourseService;
import com.example.demo.service.EnrollmentService;
import com.example.demo.service.FeePaymentService;
import com.example.demo.service.ReportService;
import com.example.demo.service.StudentService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping
public class UiController {

    private final StudentService studentService;
    private final CourseService courseService;
    private final EnrollmentService enrollmentService;
    private final AttendanceService attendanceService;
    private final FeePaymentService feePaymentService;
    private final ReportService reportService;

    public UiController(
        StudentService studentService,
        CourseService courseService,
        EnrollmentService enrollmentService,
        AttendanceService attendanceService,
        FeePaymentService feePaymentService,
        ReportService reportService
    ) {
        this.studentService = studentService;
        this.courseService = courseService;
        this.enrollmentService = enrollmentService;
        this.attendanceService = attendanceService;
        this.feePaymentService = feePaymentService;
        this.reportService = reportService;
    }

    @GetMapping({"/", "/ui", "/ui/dashboard"})
    public String dashboard(Model model) {
        DashboardResponse dashboard = reportService.dashboard();
        model.addAttribute("dashboard", dashboard);
        return "ui/dashboard";
    }

    @GetMapping("/ui/students")
    public String students(Model model) {
        if (!model.containsAttribute("studentForm")) {
            StudentRequest form = new StudentRequest();
            form.setStatus(StudentStatus.ACTIVE);
            model.addAttribute("studentForm", form);
        }

        model.addAttribute("students", studentService.getAll());
        model.addAttribute("statuses", StudentStatus.values());
        return "ui/students";
    }

    @PostMapping("/ui/students")
    public String createStudent(
        @Valid @ModelAttribute("studentForm") StudentRequest request,
        BindingResult bindingResult,
        RedirectAttributes redirectAttributes,
        Model model
    ) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("students", studentService.getAll());
            model.addAttribute("statuses", StudentStatus.values());
            model.addAttribute("error", "Please fix validation errors.");
            return "ui/students";
        }

        try {
            studentService.create(request);
            redirectAttributes.addFlashAttribute("success", "Student created successfully.");
        } catch (BadRequestException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/ui/students";
    }

    @GetMapping("/ui/students/{id}/edit")
    public String editStudentPage(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            StudentResponse student = studentService.getById(id);
            StudentRequest form = new StudentRequest();
            form.setRollNo(student.getRollNo());
            form.setFirstName(student.getFirstName());
            form.setLastName(student.getLastName());
            form.setEmail(student.getEmail());
            form.setPhone(student.getPhone());
            form.setDateOfBirth(student.getDateOfBirth());
            form.setDepartment(student.getDepartment());
            form.setSemester(student.getSemester());
            form.setStatus(student.getStatus());

            model.addAttribute("studentId", id);
            model.addAttribute("studentForm", form);
            model.addAttribute("statuses", StudentStatus.values());
            return "ui/student-edit";
        } catch (ResourceNotFoundException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
            return "redirect:/ui/students";
        }
    }

    @PostMapping("/ui/students/{id}/edit")
    public String updateStudent(
        @PathVariable Long id,
        @Valid @ModelAttribute("studentForm") StudentRequest request,
        BindingResult bindingResult,
        RedirectAttributes redirectAttributes,
        Model model
    ) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("studentId", id);
            model.addAttribute("statuses", StudentStatus.values());
            model.addAttribute("error", "Please fix validation errors.");
            return "ui/student-edit";
        }

        try {
            studentService.update(id, request);
            redirectAttributes.addFlashAttribute("success", "Student updated successfully.");
            return "redirect:/ui/students";
        } catch (BadRequestException | ResourceNotFoundException ex) {
            model.addAttribute("studentId", id);
            model.addAttribute("statuses", StudentStatus.values());
            model.addAttribute("error", ex.getMessage());
            return "ui/student-edit";
        }
    }

    @PostMapping("/ui/students/{id}/delete")
    public String deleteStudent(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            studentService.delete(id);
            redirectAttributes.addFlashAttribute("success", "Student deleted successfully.");
        } catch (ResourceNotFoundException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/ui/students";
    }

    @GetMapping("/ui/courses")
    public String courses(Model model) {
        if (!model.containsAttribute("courseForm")) {
            model.addAttribute("courseForm", new CourseRequest());
        }
        model.addAttribute("courses", courseService.getAll());
        return "ui/courses";
    }

    @PostMapping("/ui/courses")
    public String createCourse(
        @Valid @ModelAttribute("courseForm") CourseRequest request,
        BindingResult bindingResult,
        RedirectAttributes redirectAttributes,
        Model model
    ) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("courses", courseService.getAll());
            model.addAttribute("error", "Please fix validation errors.");
            return "ui/courses";
        }

        try {
            courseService.create(request);
            redirectAttributes.addFlashAttribute("success", "Course created successfully.");
        } catch (BadRequestException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/ui/courses";
    }

    @GetMapping("/ui/courses/{id}/edit")
    public String editCoursePage(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            CourseResponse course = courseService.getById(id);
            CourseRequest form = new CourseRequest();
            form.setCode(course.getCode());
            form.setTitle(course.getTitle());
            form.setCredits(course.getCredits());
            form.setDepartment(course.getDepartment());
            form.setSemester(course.getSemester());

            model.addAttribute("courseId", id);
            model.addAttribute("courseForm", form);
            return "ui/course-edit";
        } catch (ResourceNotFoundException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
            return "redirect:/ui/courses";
        }
    }

    @PostMapping("/ui/courses/{id}/edit")
    public String updateCourse(
        @PathVariable Long id,
        @Valid @ModelAttribute("courseForm") CourseRequest request,
        BindingResult bindingResult,
        RedirectAttributes redirectAttributes,
        Model model
    ) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("courseId", id);
            model.addAttribute("error", "Please fix validation errors.");
            return "ui/course-edit";
        }

        try {
            courseService.update(id, request);
            redirectAttributes.addFlashAttribute("success", "Course updated successfully.");
            return "redirect:/ui/courses";
        } catch (BadRequestException | ResourceNotFoundException ex) {
            model.addAttribute("courseId", id);
            model.addAttribute("error", ex.getMessage());
            return "ui/course-edit";
        }
    }

    @PostMapping("/ui/courses/{id}/delete")
    public String deleteCourse(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            courseService.delete(id);
            redirectAttributes.addFlashAttribute("success", "Course deleted successfully.");
        } catch (ResourceNotFoundException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/ui/courses";
    }

    @GetMapping("/ui/enrollments")
    public String enrollments(Model model) {
        if (!model.containsAttribute("enrollmentForm")) {
            EnrollmentRequest form = new EnrollmentRequest();
            model.addAttribute("enrollmentForm", form);
        }
        if (!model.containsAttribute("gradeForm")) {
            model.addAttribute("gradeForm", new EnrollmentGradeRequest());
        }
        loadEnrollmentPageData(model);
        return "ui/enrollments";
    }

    @PostMapping("/ui/enrollments")
    public String createEnrollment(
        @Valid @ModelAttribute("enrollmentForm") EnrollmentRequest request,
        BindingResult bindingResult,
        RedirectAttributes redirectAttributes,
        Model model
    ) {
        if (bindingResult.hasErrors()) {
            loadEnrollmentPageData(model);
            model.addAttribute("gradeForm", new EnrollmentGradeRequest());
            model.addAttribute("error", "Please fix validation errors.");
            return "ui/enrollments";
        }

        try {
            enrollmentService.create(request);
            redirectAttributes.addFlashAttribute("success", "Enrollment added successfully.");
        } catch (BadRequestException | ResourceNotFoundException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/ui/enrollments";
    }

    @PostMapping("/ui/enrollments/{id}/grade")
    public String updateEnrollmentGrade(
        @PathVariable Long id,
        @ModelAttribute("gradeForm") EnrollmentGradeRequest request,
        RedirectAttributes redirectAttributes
    ) {
        try {
            enrollmentService.updateGrade(id, request);
            redirectAttributes.addFlashAttribute("success", "Grade updated successfully.");
        } catch (BadRequestException | ResourceNotFoundException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/ui/enrollments";
    }

    @PostMapping("/ui/enrollments/{id}/delete")
    public String deleteEnrollment(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            enrollmentService.delete(id);
            redirectAttributes.addFlashAttribute("success", "Enrollment deleted successfully.");
        } catch (ResourceNotFoundException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/ui/enrollments";
    }

    @GetMapping("/ui/attendance")
    public String attendance(Model model) {
        if (!model.containsAttribute("attendanceForm")) {
            model.addAttribute("attendanceForm", new AttendanceRequest());
        }
        loadAttendancePageData(model);
        return "ui/attendance";
    }

    @PostMapping("/ui/attendance")
    public String createAttendance(
        @Valid @ModelAttribute("attendanceForm") AttendanceRequest request,
        BindingResult bindingResult,
        RedirectAttributes redirectAttributes,
        Model model
    ) {
        if (bindingResult.hasErrors()) {
            loadAttendancePageData(model);
            model.addAttribute("error", "Please fix validation errors.");
            return "ui/attendance";
        }

        try {
            attendanceService.create(request);
            redirectAttributes.addFlashAttribute("success", "Attendance recorded successfully.");
        } catch (ResourceNotFoundException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/ui/attendance";
    }

    @PostMapping("/ui/attendance/{id}/delete")
    public String deleteAttendance(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            attendanceService.delete(id);
            redirectAttributes.addFlashAttribute("success", "Attendance record deleted successfully.");
        } catch (ResourceNotFoundException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/ui/attendance";
    }

    @GetMapping("/ui/fees")
    public String fees(Model model) {
        if (!model.containsAttribute("feeForm")) {
            FeePaymentRequest request = new FeePaymentRequest();
            request.setStatus(PaymentStatus.SUCCESS);
            request.setMode(PaymentMode.UPI);
            model.addAttribute("feeForm", request);
        }
        loadFeesPageData(model);
        return "ui/fees";
    }

    @PostMapping("/ui/fees")
    public String createFeePayment(
        @Valid @ModelAttribute("feeForm") FeePaymentRequest request,
        BindingResult bindingResult,
        RedirectAttributes redirectAttributes,
        Model model
    ) {
        if (bindingResult.hasErrors()) {
            loadFeesPageData(model);
            model.addAttribute("error", "Please fix validation errors.");
            return "ui/fees";
        }

        try {
            feePaymentService.create(request);
            redirectAttributes.addFlashAttribute("success", "Fee payment recorded successfully.");
        } catch (ResourceNotFoundException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/ui/fees";
    }

    @PostMapping("/ui/fees/{id}/delete")
    public String deleteFeePayment(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            feePaymentService.delete(id);
            redirectAttributes.addFlashAttribute("success", "Fee payment deleted successfully.");
        } catch (ResourceNotFoundException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/ui/fees";
    }

    private void loadEnrollmentPageData(Model model) {
        List<EnrollmentResponse> enrollments = enrollmentService.getAll();
        model.addAttribute("enrollments", enrollments);
        model.addAttribute("students", studentService.getAll());
        model.addAttribute("courses", courseService.getAll());
        model.addAttribute("grades", Grade.values());
    }

    private void loadAttendancePageData(Model model) {
        List<AttendanceResponse> attendance = attendanceService.getAll();
        model.addAttribute("attendanceRecords", attendance);
        model.addAttribute("enrollments", enrollmentService.getAll());
        model.addAttribute("statuses", AttendanceStatus.values());
    }

    private void loadFeesPageData(Model model) {
        List<FeePaymentResponse> payments = feePaymentService.getAll();
        model.addAttribute("payments", payments);
        model.addAttribute("students", studentService.getAll());
        model.addAttribute("paymentModes", PaymentMode.values());
        model.addAttribute("paymentStatuses", PaymentStatus.values());
    }
}
