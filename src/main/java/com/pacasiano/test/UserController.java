package com.pacasiano.test;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public String Index() {
        return "Test api";
    }

    @PostMapping("/register")
    public String Register(@RequestBody RegisterRequest request) {
        return userService.register(request.username(), request.email(), request.password());
    }

    @PostMapping("/login")
    public User Login(@RequestBody LoginRequest request) {
        return userService.login(request.username(), request.password());
    }

    public record RegisterRequest(String username, String password, String email) {}
    public record LoginRequest(String username, String password) {}

}
