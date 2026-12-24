package com.portfolio.service;

import com.portfolio.model.Project;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectService {

    public List<Project> findAll() {
        return List.of(
                new Project(1L, "Task Tracker", "A simple board for planning weekly tasks, with labels, due dates and progress tracking.",
                        "Java, Spring Boot, MySQL", "", ""),
                new Project(2L, "Book Library", "A catalogue app for searching, borrowing and returning books in a small community library.",
                        "React, JavaScript, SQL", "", "")
        );
    }
}