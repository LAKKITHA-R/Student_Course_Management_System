package com.training.Repository;

import com.training.Entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

    @Query("SELECT c FROM Course c WHERE c.credits > 3 AND c.student.department = 'CSE' AND c.student.cgpa > 8.0")
    List<Course> findEligibleCourses();
}