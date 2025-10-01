package com.ecommmerce.demoApp.controller;

import com.ecommmerce.demoApp.dto.UserRequest;
import com.ecommmerce.demoApp.dto.UserResponse;
import com.ecommmerce.demoApp.service.UserService;
import com.ecommmerce.demoApp.model.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/api/")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/us")
    @ResponseStatus(HttpStatus.OK)
    public List<UserResponse> getAllUsers() {
        return userService.getAllUsers();
    }

    @PostMapping("/user")
    @ResponseStatus(HttpStatus.CREATED)
    public List<UserResponse> addNewOne(@RequestBody UserRequest us) {
        return Collections.singletonList(userService.addNewOne(us));
    }

    @GetMapping("/users/{userId}")
    public UserResponse getUserById(@PathVariable("userId") Integer userId) {
        return userService.getUSERById(userId);
    }

    @PutMapping("/userModified/{userId}")
    public ResponseEntity<String> modifyUser(@PathVariable("userId") Integer userId, @RequestBody User user) {
        boolean updated = userService.modifyUser(user, userId);
        if (updated) {
            return ResponseEntity.ok("User updated succesfully");
        }
        return ResponseEntity.notFound().build();

    }


}
