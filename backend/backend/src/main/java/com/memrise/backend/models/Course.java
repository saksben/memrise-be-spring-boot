package com.memrise.backend.models;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "courses")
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

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSlug() {
        return slug;
    }

    public void setSlug(String slug) {
        this.slug = slug;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public User getAuthor() {
        return author;
    }

    public void setAuthor(User author) {
        this.author = author;
    }

    public List<Lesson> getLessons() {
        return lessons;
    }

    public void setLessons(List<Lesson> lessons) {
        this.lessons = lessons;
    }

    public Set<User> getStudents() { 
        return students; 
    }

    public void setStudents(Set<User> students) { 
        this.students = students; 
    }

    public Language getKnownLanguage() {
        return knownLanguage;
    }

    public void setKnownLanguage(Language knownLanguage) {
        this.knownLanguage = knownLanguage;
    }

    public Language getLearnLanguage() {
        return learnLanguage;
    }

    public void setLearnLanguage(Language learnLanguage) {
        this.learnLanguage = learnLanguage;
    }
}
