package com.javaclub.crud.controllers;

import com.javaclub.crud.models.User;
import com.javaclub.crud.services.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    @PostMapping
    public User createUser(@Valid @RequestBody User user) {
        return userService.createUser(user);
    }

    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @Valid @RequestBody User userDetails) {
        return ResponseEntity.ok(userService.updateUser(id, userDetails));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{userId}/groups/{groupId}")
    public ResponseEntity<User> addUserToGroup(@PathVariable Long userId, @PathVariable Long groupId) {
        return ResponseEntity.ok(userService.addUserToGroup(userId, groupId));
    }

    @DeleteMapping("/{userId}/groups/{groupId}")
    public ResponseEntity<User> removeUserFromGroup(@PathVariable Long userId, @PathVariable Long groupId) {
        return ResponseEntity.ok(userService.removeUserFromGroup(userId, groupId));
    }
}
