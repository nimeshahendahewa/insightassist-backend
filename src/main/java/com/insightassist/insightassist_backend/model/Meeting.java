package com.insightassist.insightassist_backend.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "meetings")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Meeting {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private String description;

    @ManyToOne
    @JoinColumn(name = "team_id", nullable = false)
    private Team team;

    @Column(name = "meeting_date", nullable = false)
    private LocalDate meetingDate;

    @Column(name = "meeting_time", nullable = false)
    private LocalTime meetingTime;

    private String duration;

    @Enumerated(EnumType.STRING)
    private MeetingType type = MeetingType.PLANNING;

    private String location;

    @Column(name = "participants_count")
    private Integer participantsCount = 0;

    @Enumerated(EnumType.STRING)
    private MeetingStatus status = MeetingStatus.SCHEDULED;

    @Column(name = "created_at")
    private java.time.LocalDateTime createdAt;

    public enum MeetingType {
        PLANNING, REVIEW, TECHNICAL, DEMO, KICKOFF, RETROSPECTIVE
    }

    public enum MeetingStatus {
        SCHEDULED, CANCELLED, COMPLETED
    }
}