package com.onkar.demojava.controller;

import com.onkar.demojava.entity.User;
import com.onkar.demojava.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)        // This annotation specifies that the HTTP response status code for this method should be 201 Created.
    public User create(@RequestBody User user) {   // The @RequestBody annotation tells Spring to deserialize the incoming JSON request body into a User object.
        return userService.createUser(user);
    }

    @GetMapping
    public List<User> getAll() {
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public User getOne(@PathVariable Long id) {
        return userService.getUser(id);
    }

    @PutMapping("/{id}")
    public User update(@PathVariable Long id, @RequestBody User updated) {
        return userService.updateUser(id, updated);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)     // This annotation specifies that the HTTP response status code for this method should be 204 No Content.
    public void delete(@PathVariable Long id) {
        userService.deleteUser(id);
    }
}
