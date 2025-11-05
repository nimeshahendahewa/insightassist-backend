package com.insightassist.insightassist_backend.controller;

import com.insightassist.insightassist_backend.model.*;
import com.insightassist.insightassist_backend.service.TeamCollaborationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/team-collaboration")
@CrossOrigin(origins = "http://localhost:3000")
public class TeamCollaborationController {

    @Autowired
    private TeamCollaborationService teamCollaborationService;

    // Dashboard Statistics
    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getTeamStats(@RequestParam(required = false) String team) {
        Map<String, Object> stats;
        if (team != null && !team.equals("All Team")) {
            stats = teamCollaborationService.getTeamCollaborationStats(team);
        } else {
            stats = teamCollaborationService.getAllTeamsStats();
        }
        return ResponseEntity.ok(stats);
    }

    // Team Members
    @GetMapping("/team-members")
    public ResponseEntity<List<TeamMember>> getTeamMembers(@RequestParam(required = false) String team) {
        List<TeamMember> teamMembers;
        if (team != null && !team.equals("All Teams")) {
            teamMembers = teamCollaborationService.getTeamMembersByTeam(team);
        } else {
            teamMembers = teamCollaborationService.getAllTeamMembers();
        }
        return ResponseEntity.ok(teamMembers);
    }

    // Projects
    @GetMapping("/projects")
    public ResponseEntity<List<Project>> getProjects(@RequestParam(required = false) String team) {
        List<Project> projects;
        if (team != null && !team.equals("All Teams")) {
            projects = teamCollaborationService.getProjectsByTeam(team);
        } else {
            projects = teamCollaborationService.getAllProjects();
        }
        return ResponseEntity.ok(projects);
    }


    // Team Activities
    @GetMapping("/activities")
    public ResponseEntity<List<TeamActivity>> getTeamActivities(@RequestParam(required = false) String team) {
        List<TeamActivity> activities;
        if (team != null && !team.equals("All Teams")) {
            activities = teamCollaborationService.getTeamActivitiesByTeam(team);
        } else {
            activities = teamCollaborationService.getAllTeamActivities();
        }
        return ResponseEntity.ok(activities);
    }

    // Meetings
    @GetMapping("/meetings")
    public ResponseEntity<List<Meeting>> getMeetings(@RequestParam(required = false) String team) {
        List<Meeting> meetings;
        if (team != null && !team.equals("All Teams")) {
            meetings = teamCollaborationService.getMeetingsByTeam(team);
        } else {
            meetings = teamCollaborationService.getAllMeetings();
        }
        return ResponseEntity.ok(meetings);
    }

    // Collaboration Schedules
    @GetMapping("/collaboration-schedules")
    public ResponseEntity<List<CollaborationSchedule>> getCollaborationSchedules(@RequestParam(required = false) String team) {
        List<CollaborationSchedule> schedules;
        if (team != null && !team.equals("All Teams")) {
            schedules = teamCollaborationService.getCollaborationSchedulesByTeam(team);
        } else {
            schedules = teamCollaborationService.getAllCollaborationSchedules();
        }
        return ResponseEntity.ok(schedules);
    }

    // Deadlines
    @GetMapping("/deadlines")
    public ResponseEntity<List<Deadline>> getDeadlines(@RequestParam(required = false) String team) {
        List<Deadline> deadlines;
        if (team != null && !team.equals("All Teams")) {
            deadlines = teamCollaborationService.getDeadlinesByTeam(team);
        } else {
            deadlines = teamCollaborationService.getAllDeadlines();
        }
        return ResponseEntity.ok(deadlines);
    }
}