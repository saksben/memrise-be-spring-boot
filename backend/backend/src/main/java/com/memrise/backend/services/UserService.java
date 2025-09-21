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
        user.setFirstName(dto.firstName);
        user.setLastName(dto.lastName);
        user.setPoints(dto.points != null ? dto.points : 0);
        user.setUsername(dto.username);
        user.setPassword(dto.password);
        user.setToLearnPer(dto.toLearnPer != null ? dto.toLearnPer : 5);
        user.setToReviewPer(dto.toReviewPer != null ? dto.toReviewPer : 25);
        user.setToSpeedPer(dto.toSpeedPer != null ? dto.toSpeedPer : 100);
        user.setToDifficultPer(dto.toDifficultPer != null ? dto.toDifficultPer : 5);
        return userRepository.save(user);
    }

    // Update User
    public User update(Long id, UpdateUserDto dto) {
        User user = findOne(id);
        if (dto.firstName != null) user.setFirstName(dto.firstName);
        if (dto.lastName != null) user.setLastName(dto.lastName);
        if (dto.points != null) user.setPoints(dto.points);
        if (dto.password != null) user.setPassword(dto.password);
        if (dto.toLearnPer != null) user.setToLearnPer(dto.toLearnPer);
        if (dto.toReviewPer != null) user.setToReviewPer(dto.toReviewPer);
        if (dto.toSpeedPer != null) user.setToSpeedPer(dto.toSpeedPer);
        if (dto.toDifficultPer != null) user.setToDifficultPer(dto.toDifficultPer);
        return userRepository.save(user);
    }

    // Delete User
    public void delete(Long id) {
        findOne(id);
        userRepository.deleteById(id);
    }
}
