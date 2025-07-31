package com.saas.userservice.controller;

import com.saas.userservice.dto.UserRequestDTO;
import com.saas.userservice.dto.UserResponseDTO;
import com.saas.userservice.model.User;
import com.saas.userservice.repository.UserRepository;
import com.saas.userservice.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;
    private final UserRepository userRepository;

    public UserController(UserService userService, UserRepository userRepository) {
        this.userService = userService;
        this.userRepository = userRepository;
    }

    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @PostMapping
    public ResponseEntity<UserResponseDTO> createUser(@Valid @RequestBody UserRequestDTO request) {
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setRole(request.getRole());

        User saved = userRepository.save(user);
        return ResponseEntity.ok(
                new UserResponseDTO(saved.getId(), saved.getName(), saved.getEmail(), saved.getRole())
        );
    }

}
