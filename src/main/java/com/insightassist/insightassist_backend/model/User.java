package com.insightassist.insightassist_backend.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    private String department;
    private String role;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    // Custom constructor without id and createdAt
    public User(String username, String password, String name, String email, String department, String role) {
        this.username = username;
        this.password = password;
        this.name = name;
        this.email = email;
        this.department = department;
        this.role = role;
        this.createdAt = LocalDateTime.now();
    }
}