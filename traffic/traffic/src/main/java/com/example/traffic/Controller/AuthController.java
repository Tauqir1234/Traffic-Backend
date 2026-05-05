package com.example.traffic.Controller;

import com.example.traffic.Entity.User;
import com.example.traffic.Repository.UserRepository;
import com.example.traffic.Service.UserService;
import com.example.traffic.dto.LoginRequest;
import com.example.traffic.dto.UserRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin
public class AuthController {
    private final UserService service;

    public AuthController(UserService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public User register(@RequestBody UserRequest req) {
        User user = new User();
        user.setName(req.getName());
        user.setEmail(req.getEmail());
        user.setPassword(req.getPassword());

        return service.register(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest req) {

        User user = new User();
        user.setEmail(req.getEmail());
        user.setPassword(req.getPassword());

        return service.login(user);
    }
}
