package com.memrise.backend.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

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
    private User author;

    // Users enrolled in the Course
    @ManyToMany(mappedBy = "courses")
    private Set<User> students = new HashSet<>();

    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL)
    private List<Lesson> lessons;

    @ManyToOne
    @JoinColumn(name = "known_language_id", nullable = false)
    private Language knownLanguage;

    @ManyToOne
    @JoinColumn(name = "learn_language_id", nullable = false)
    private Language learnLanguage;
}
