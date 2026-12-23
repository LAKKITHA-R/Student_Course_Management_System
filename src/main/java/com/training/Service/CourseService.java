package com.training.Service;

import com.training.Entity.Course;
import com.training.Entity.Student;
import com.training.Repository.CourseRepository;
import com.training.Repository.StudentRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private StudentRepository studentRepository;

    // Create
    public Course addCourse(Course course) {

        if (course.getStudent() == null ||
                course.getStudent().getStudentId() == null) {
            throw new RuntimeException("Student ID is required");
        }

        Long studentId = course.getStudent().getStudentId();

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() ->
                        new RuntimeException("Student not found"));

        course.setStudent(student);

        return courseRepository.save(course);
    }

    // Read
    public Course getCourse(Long id) {

        return courseRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Course not found"));
    }

    // Update
    public Course updateCourse(Long id, Course newCourse) {

        Course course = courseRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Course not found"));

        course.setCourseName(newCourse.getCourseName());
        course.setDepartment(newCourse.getDepartment());
        course.setCredits(newCourse.getCredits());

        if (newCourse.getStudent() != null) {

            Long studentId = newCourse.getStudent().getStudentId();

            Student student = studentRepository.findById(studentId)
                    .orElseThrow(() ->
                            new RuntimeException(
                                    "Student not found"));

            course.setStudent(student);
        }

        return courseRepository.save(course);
    }

    // Delete
    public void deleteCourse(Long id) {

        if (!courseRepository.existsById(id)) {
            throw new RuntimeException(
                    "Course not found");
        }

        courseRepository.deleteById(id);
    }

    // Conditional SELECT
    public List<Course> getEligibleCourses() {

        return courseRepository.findEligibleCourses();
    }
}