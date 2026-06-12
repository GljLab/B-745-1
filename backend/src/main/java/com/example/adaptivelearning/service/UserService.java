package com.example.adaptivelearning.service;

import com.example.adaptivelearning.entity.User;
import com.example.adaptivelearning.repository.UserRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostConstruct
    public void initData() {
        // Init Admin
        if (userRepository.findByUsername("admin").isEmpty()) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword("123456"); // 明文
            admin.setEmail("admin@example.com");
            admin.setRole(User.Role.ADMIN);
            admin.setNickname("管理员");
            admin.setBio("系统管理员");
            admin.setLearningGoals("管理系统");
            userRepository.save(admin);
        }

        // Init User
        if (userRepository.findByUsername("user").isEmpty()) {
            User user = new User();
            user.setUsername("user");
            user.setPassword("user123");
            user.setEmail("user@example.com");
            user.setRole(User.Role.USER);
            user.setNickname("普通用户");
            user.setBio("热爱编程的学生");
            user.setLearningGoals("学习 Java 和 Spring Boot");
            userRepository.save(user);
        }
    }

    @Transactional
    public User register(User user) {
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new RuntimeException("用户名已存在");
        }
        // user.setRole(User.Role.USER); // Default to USER if not set, or let controller handle
        return userRepository.save(user);
    }

    public User login(String username, String password) {
        Optional<User> userOpt = userRepository.findByUsername(username);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            if (user.getPassword().equals(password)) {
                return user;
            }
        }
        return null;
    }

    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }
}
