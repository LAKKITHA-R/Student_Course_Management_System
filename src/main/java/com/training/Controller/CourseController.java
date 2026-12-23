package com.training.Controller;

import com.training.Entity.Course;
import com.training.Service.CourseService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    @Autowired
    private CourseService courseService;

    // Create
    @PostMapping
    public Course addCourse(@RequestBody Course course) {

        return courseService.addCourse(course);
    }

    // Read
    @GetMapping("/{id}")
    public Course getCourse(@PathVariable Long id) {

        return courseService.getCourse(id);
    }

    // Update
    @PutMapping("/{id}")
    public Course updateCourse(
            @PathVariable Long id,
            @RequestBody Course course) {

        return courseService.updateCourse(id, course);
    }

    // Delete
    @DeleteMapping("/{id}")
    public String deleteCourse(@PathVariable Long id) {

        courseService.deleteCourse(id);

        return "Course registration deleted successfully";
    }

    // Conditional SELECT
    @GetMapping("/eligible")
    public List<Course> getEligibleCourses() {
        return courseService.getEligibleCourses();
    }
}