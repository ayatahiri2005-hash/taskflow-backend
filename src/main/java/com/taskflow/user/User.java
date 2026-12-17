package com.taskflow.user;

import jakarta.persistence.*;

@Entity
@Table(name = "users")   // "user" est un mot réservé dans PostgreSQL
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String fullName;
    @Column(nullable = false, unique = true)
    private String email;

    protected User() {}
    public User(String fullName, String email) { this.fullName = fullName; this.email = email; }

    public Long getId() { return id; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
}