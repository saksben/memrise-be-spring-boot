package com.memrise.backend.models;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "users")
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

    private String password;

    private Integer toLearnPer = 5;
    private Integer toReviewPer = 25;
    private Integer toSpeedPer = 100;
    private Integer toDifficultPer = 5;

    // Relationships
    @OneToMany(mappedBy = "author", cascade = CascadeType.ALL)
    private List<Course> createdCourses;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Enrollment> enrolledCourses;

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public Integer getPoints() {
        return points;
    }

    public void setPoints(Integer points) {
        this.points = points;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Integer getToLearnPer() {
        return toLearnPer;
    }

    public void setToLearnPer(Integer toLearnPer) {
        this.toLearnPer = toLearnPer;
    }

    public Integer getToReviewPer() {
        return toReviewPer;
    }

    public void setToReviewPer(Integer toReviewPer) {
        this.toReviewPer = toReviewPer;
    }

    public Integer getToSpeedPer() {
        return toSpeedPer;
    }

    public void setToSpeedPer(Integer toSpeedPer) {
        this.toSpeedPer = toSpeedPer;
    }

    public Integer getToDifficultPer() {
        return toDifficultPer;
    }

    public void setToDifficultPer(Integer toDifficultPer) {
        this.toDifficultPer = toDifficultPer;
    }

    public List<Course> getCreatedCourses() {
        return createdCourses;
    }

    public void setCreatedCourses(List<Course> createdCourses) {
        this.createdCourses = createdCourses;
    }

    public List<Enrollment> getEnrolledCourses() {
        return enrolledCourses;
    }

    public void setEnrolledCourses(List<Enrollment> enrolledCourses) {
        this.enrolledCourses = enrolledCourses;
    }
}
