package com.example.traffic.Service;

import com.example.traffic.Entity.User;
import com.example.traffic.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
        private final UserRepository repo;

        public UserService(UserRepository repo) {
            this.repo = repo;
        }
        public User register(User user) {

            Optional<User> existing = repo.findByEmail(user.getEmail());

            if (existing.isPresent()) {
                throw new RuntimeException("Email already exists");
            }

            if (user.getPassword().length() < 4) {
                throw new RuntimeException("Password too short");
            }

            return repo.save(user);
        }

        public String login(User user) {

            User dbUser = repo.findByEmail(user.getEmail())
                    .orElseThrow(() -> new RuntimeException("User not found"));

            if (!dbUser.getPassword().equals(user.getPassword())) {
                return "Invalid credentials";
            }

            return "Login successful | UserId: " + dbUser.getId();
        }

        public List<User> getAllUsers() {
            return repo.findAll();
        }
    public Optional<User> getUserByEmail(String email) {
        return repo.findByEmail(email);
    }

    public String updatePassword(Long userId, String newPassword) {
        User user = repo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setPassword(newPassword);
        repo.save(user);

        return "Password updated successfully";
    }

    public String deleteUser(Long userId) {
        repo.deleteById(userId);
        return "User deleted successfully";
    }
}

