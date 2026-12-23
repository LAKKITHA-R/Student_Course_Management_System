package com.training.Entity;

import com.training.Entity.Student;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "courses")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "course_id")
    private Long courseId;

    private String courseName;

    private String department;

    private Integer credits;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;
}