package com.memrise.backend.services;

import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.memrise.backend.dto.CreateUserDto;
import com.memrise.backend.dto.UpdateUserDto;
import com.memrise.backend.models.User;
import com.memrise.backend.repositories.UserRepository;

import org.springframework.http.HttpStatus;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Find all Users
    public List<User> findAll() {
        return userRepository.findAll();
    }

    // Find one User
    public User findOne(Long id) {
        return userRepository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "User with id " + id + " not found"));
    }

    // Create User
    public User create(CreateUserDto dto) {
        User user = new User();
        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
        user.setPoints(dto.getPoints() != null ? dto.getPoints() : 0);
        user.setUsername(dto.getUsername());
        user.setPassword(dto.getPassword());
        user.setToLearnPer(dto.getToLearnPer() != null ? dto.getToLearnPer() : 5);
        user.setToReviewPer(dto.getToReviewPer() != null ? dto.getToReviewPer() : 25);
        user.setToSpeedPer(dto.getToSpeedPer() != null ? dto.getToSpeedPer() : 100);
        user.setToDifficultPer(dto.getToDifficultPer() != null ? dto.getToDifficultPer() : 5);
        return userRepository.save(user);
    }

    // Update User
    public User update(Long id, UpdateUserDto dto) {
        User user = findOne(id);
        if (dto.getFirstName() != null) user.setFirstName(dto.getFirstName());
        if (dto.getLastName() != null) user.setLastName(dto.getLastName());
        if (dto.getPoints() != null) user.setPoints(dto.getPoints());
        if (dto.getPassword() != null) user.setPassword(dto.getPassword());
        if (dto.getToLearnPer() != null) user.setToLearnPer(dto.getToLearnPer());
        if (dto.getToReviewPer() != null) user.setToReviewPer(dto.getToReviewPer());
        if (dto.getToSpeedPer() != null) user.setToSpeedPer(dto.getToSpeedPer());
        if (dto.getToDifficultPer() != null) user.setToDifficultPer(dto.getToDifficultPer());
        return userRepository.save(user);
    }

    // Delete User
    public void delete(Long id) {
        findOne(id);
        userRepository.deleteById(id);
    }
}
