package com.insightassist.insightassist_backend.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDate;

@Entity
@Table(name = "projects")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Project {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String description;

    @ManyToOne
    @JoinColumn(name = "team_id", nullable = false)
    private Team team;

    private Integer progress = 0;

    private LocalDate deadline;

    @Enumerated(EnumType.STRING)
    private ProjectStatus status = ProjectStatus.PLANNED;

    @Enumerated(EnumType.STRING)
    private Priority priority = Priority.MEDIUM;

    @Column(name = "total_tasks")
    private Integer totalTasks = 0;

    @Column(name = "tasks_completed")
    private Integer tasksCompleted = 0;

    @Column(name = "created_at")
    private java.time.LocalDateTime createdAt;

    public enum ProjectStatus {
        PLANNED, IN_PROGRESS, COMPLETED, DELAYED
    }

    public enum Priority {
        LOW, MEDIUM, HIGH
    }
}