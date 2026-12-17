package com.taskflow.project;

import jakarta.persistence.*;

@Entity
@Table(name = "projects")
public class Project {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    protected Project() {}
    public Project(String name) { this.name = name; }

    public Long getId() { return id; }
    public String getName() { return name; }
}