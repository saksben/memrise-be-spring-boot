package com.memrise.backend.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
@Table(name = "lessons")
@Getter
@Setter
@NoArgsConstructor
public class Lesson {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private Integer lessonIndex;

    // Relations
    @ManyToOne(fetch = FetchType.LAZY) // Lazy FetchType avoids unnecessary joins
    @JoinColumn(name = "course_id", nullable = false)
    @JsonBackReference // Avoid recursion to course
    private Course course;

    @OneToMany(mappedBy = "lesson", cascade = CascadeType.ALL, orphanRemoval = true) // orphanRemoval deletes Words when Lesson is deleted
    @JsonManagedReference
    private List<Word> words = new ArrayList<>();
}
