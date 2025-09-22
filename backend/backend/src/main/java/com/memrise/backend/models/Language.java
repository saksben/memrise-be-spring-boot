package com.memrise.backend.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import java.util.HashSet;

@Entity
@Table(name = "languages")
@Getter
@Setter
@NoArgsConstructor
public class Language {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String name;

    private String slug;

    // Relations
    // Courses where this Language is the Language the User already knows
    @OneToMany(mappedBy = "knownLanguage", cascade = CascadeType.ALL)
    @JsonManagedReference
    private Set<Course> knownCourses = new HashSet<>();

    // Courses where this Language is the Language the User wants to learn
    @OneToMany(mappedBy = "learnLanguage", cascade = CascadeType.ALL)
    @JsonManagedReference
    private Set<Course> learnedCourses = new HashSet<>();
}
