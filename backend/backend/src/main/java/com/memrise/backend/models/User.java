package com.memrise.backend.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;

    @Column(nullable = true)
    private Integer points = 0;

    @Column(unique = true, nullable = false)
    private String username;

    @JsonIgnore
    private String password;

    private Integer toLearnPer = 5;
    private Integer toReviewPer = 25;
    private Integer toSpeedPer = 100;
    private Integer toDifficultPer = 5;

    // Relationships
    // Courses that this User has created
    @OneToMany(mappedBy = "author", cascade = CascadeType.ALL)
    @JsonIgnore // Prevents infinite recursion
    private Set<Course> createdCourses = new HashSet<>();

    // Courses that this User is enrolled in
    @ManyToMany
    @JoinTable(
        name = "enrollments",
        joinColumns = @JoinColumn(name = "user_id"),
        inverseJoinColumns = @JoinColumn(name = "course_id")
    )
    private Set<Course> courses = new HashSet<>();
}
