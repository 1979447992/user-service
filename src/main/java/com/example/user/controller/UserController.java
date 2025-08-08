package com.example.user.controller;

import com.example.user.entity.User;
import com.example.user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @Value("${app.environment:development}")
    private String environment;

    @Value("${app.service.name:user-service}")
    private String serviceName;

    @GetMapping("/")
    public Map<String, Object> info() {
        Map<String, Object> response = new HashMap<>();
        response.put("service", serviceName);
        response.put("environment", environment);
        response.put("timestamp", LocalDateTime.now().toString());
        response.put("message", "User Service is running in " + environment);
        return response;
    }

    @GetMapping
    public List<User> getAllUsers() {
        return userService.findAllUsers();
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.findUserById(id);
    }

    @PostMapping
    public User createUser(@RequestBody User user) {
        return userService.saveUser(user);
    }

    @GetMapping("/health")
    public Map<String, Object> health() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "healthy");
        response.put("service", serviceName);
        response.put("environment", environment);
        return response;
    }
}
