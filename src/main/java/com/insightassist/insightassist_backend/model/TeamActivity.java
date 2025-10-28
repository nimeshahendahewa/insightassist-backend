package com.insightassist.insightassist_backend.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity
@Table(name = "team_activities")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TeamActivity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private String description;

    @Enumerated(EnumType.STRING)
    private ActivityType type;

    @ManyToOne
    @JoinColumn(name = "team_id", nullable = false)
    private Team team;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Enumerated(EnumType.STRING)
    private ActivityStatus status = ActivityStatus.PENDING;

    private LocalDateTime timestamp;

    public enum ActivityType {
        PROJECT_UPDATE, MEETING, CODE_REVIEW, DISCUSSION,
        DOCUMENTATION, ISSUE, DEPLOYMENT, TESTING, PLANNING
    }

    public enum ActivityStatus {
        PENDING, IN_PROGRESS, COMPLETED
    }
}