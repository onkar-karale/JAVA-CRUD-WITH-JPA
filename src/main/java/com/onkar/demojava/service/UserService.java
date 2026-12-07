package com.onkar.demojava.service;

import com.onkar.demojava.entity.User;
import com.onkar.demojava.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.logging.Logger;

@Service                  // @Service is a label that tells Spring to create one UserService and keep it ready.
public class UserService {

    private final UserRepository userRepository;
    private final Logger logger = Logger.getLogger(UserService.class.getName());

    // Constructor dependency injection is used here to inject the UserRepository dependency into the UserService.
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User createUser(User user) {
        logger.info("Creating user: " + user);
        return userRepository.save(user);
    }

    public List<User> getAllUsers() {
        logger.info("Fetching all users");
        return userRepository.findAll();
    }

    public User getUser(Long id) {
        logger.info("Fetching user with ID: " + id);
        return userRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found with id " + id));
    }

    public User updateUser(Long id, User updated) {
        User existing = getUser(id);            // 404 if missing
        existing.setFirstName(updated.getFirstName());
        existing.setLastName(updated.getLastName());
        existing.setEmail(updated.getEmail());
        return userRepository.save(existing);
    }

    public void deleteUser(Long id) {
        User existing = getUser(id);            // 404 if missing
        userRepository.delete(existing);
    }
}
