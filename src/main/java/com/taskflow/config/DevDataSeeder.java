package com.taskflow.config;

import com.taskflow.project.*;
import com.taskflow.team.TeamService;
import com.taskflow.user.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DevDataSeeder implements CommandLineRunner {

    private final UserRepository users;
    private final ProjectRepository projects;
    private final TeamService team;

    public DevDataSeeder(UserRepository users, ProjectRepository projects, TeamService team) {
        this.users = users;
        this.projects = projects;
        this.team = team;
    }

    @Override
    public void run(String... args) {
        if (users.count() > 0) return;
        User amine = users.save(new User("Amine Berrada", "amine@example.com"));
        users.save(new User("Sara Lahlou", "sara@example.com"));
        users.save(new User("Youssef Kabbaj", "youssef@example.com"));
        Project alpha = projects.save(new Project("Projet Alpha"));
        team.addOwner(alpha, amine);
    }
}
