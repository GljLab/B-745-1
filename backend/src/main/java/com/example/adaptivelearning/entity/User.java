package com.example.adaptivelearning.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    // WARN: User requested plaintext password.
    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    private String avatar;
    private String nickname;
    private String bio; // 个人简介
    private String learningGoals; // 学习目标

    public enum Role {
        USER, ADMIN
    }
}
