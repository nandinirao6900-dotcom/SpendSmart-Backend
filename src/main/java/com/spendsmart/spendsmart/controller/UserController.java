
package com.spendsmart.spendsmart.controller;

import com.spendsmart.spendsmart.dto.UserResponse;
import com.spendsmart.spendsmart.entity.User;
import com.spendsmart.spendsmart.service.UserService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // User Registration API
    @PostMapping("/register")
    public UserResponse registerUser(
            @Valid @RequestBody User user) {

        User savedUser = userService.registerUser(user);

        return new UserResponse(
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail()
        );
    }
}
