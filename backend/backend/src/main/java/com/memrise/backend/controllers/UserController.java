package com.memrise.backend.controllers;

import org.springframework.web.bind.annotation.*;

import com.memrise.backend.dto.CreateUserDto;
import com.memrise.backend.dto.UpdateUserDto;
import com.memrise.backend.models.User;
import com.memrise.backend.services.UserService;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // CRUD routes
    @GetMapping
    public List<User> findAll() {
        return userService.findAll();
    }

    @GetMapping("/{id}")
    public User findOne(@PathVariable Long id) {
        return userService.findOne(id);
    }

    @PostMapping
    public User create(@RequestBody CreateUserDto dto) {
        return userService.create(dto);
    }

    @PatchMapping("/{id}")
    public User update(@PathVariable Long id, @RequestBody UpdateUserDto dto) {
        return userService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        userService.delete(id);
    }
}
