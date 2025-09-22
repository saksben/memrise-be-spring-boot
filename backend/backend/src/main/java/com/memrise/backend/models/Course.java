package com.memrise.backend.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
@Table(name = "courses")
@Getter
@Setter
@NoArgsConstructor
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String slug;
    private String description;

    // Relations
    // Author of the Course
    @ManyToOne
    @JoinColumn(name = "author_id", nullable = false)
    @JsonIgnore
    private User author;

    // Users enrolled in the Course
    @ManyToMany(mappedBy = "courses")
    @JsonIgnore
    private Set<User> students = new HashSet<>();

    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL)
    @JsonManagedReference // Forward reference for lessons
    private List<Lesson> lessons;

    @ManyToOne
    @JoinColumn(name = "known_language_id", nullable = false)
    @JsonIgnoreProperties({"knownCourses", "learnedCourses"})
    private Language knownLanguage;

    @ManyToOne
    @JoinColumn(name = "learn_language_id", nullable = false)
    @JsonIgnoreProperties({"knownCourses", "learnedCourses"})
    private Language learnLanguage;
}
