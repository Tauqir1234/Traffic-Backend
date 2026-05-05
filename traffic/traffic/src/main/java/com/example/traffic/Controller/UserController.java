package com.example.traffic.Controller;

import com.example.traffic.Service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@CrossOrigin
public class UserController {
    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @GetMapping
    public Object getAllUsers() {
        return service.getAllUsers();
    }

    @GetMapping("/{email}")
    public Object getUserByEmail(@PathVariable String email) {
        return service.getUserByEmail(email);
    }

    @PutMapping("/password/{id}")
    public String updatePassword(@PathVariable Long id,
                                 @RequestParam String password) {
        return service.updatePassword(id, password);
    }

    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {
        return service.deleteUser(id);
    }
}
