// TeamCollaborationController.java
package com.insightassist.insightassist_backend.controller;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.insightassist.insightassist_backend.model.Activity;
import com.insightassist.insightassist_backend.model.CollaborationSchedule;
import com.insightassist.insightassist_backend.model.Deadline;
import com.insightassist.insightassist_backend.model.Meeting;
import com.insightassist.insightassist_backend.model.Project;
import com.insightassist.insightassist_backend.model.Team;
import com.insightassist.insightassist_backend.model.TeamMember;
import com.insightassist.insightassist_backend.service.TeamCollaborationService;

@RestController
@RequestMapping("/api/team-collaboration")
@CrossOrigin(origins = "http://localhost:3000")
public class TeamCollaborationController {

    @Autowired
    private TeamCollaborationService teamCollaborationService;

    // Teams
    @GetMapping("/teams")
    public ResponseEntity<List<Team>> getAllTeams() {
        return ResponseEntity.ok(teamCollaborationService.getAllTeams());
    }

    @GetMapping("/teams/{id}")
    public ResponseEntity<Team> getTeamById(@PathVariable Long id) {
        Optional<Team> team = teamCollaborationService.getTeamById(id);
        return team.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    // Team Members
    @GetMapping("/team-members")
    public ResponseEntity<List<TeamMember>> getTeamMembers(@RequestParam(required = false) String team) {
        if (team != null && !team.equals("All Teams")) {
            Optional<Team> teamObj = teamCollaborationService.getTeamByName(team);
            if (teamObj.isPresent()) {
                return ResponseEntity.ok(teamCollaborationService.getTeamMembersByTeam(teamObj.get().getId()));
            }
        }
        return ResponseEntity.ok(teamCollaborationService.getAllTeamMembers());
    }

    // Projects
    @GetMapping("/projects")
    public ResponseEntity<List<Project>> getProjects(@RequestParam(required = false) String team) {
        if (team != null && !team.equals("All Teams")) {
            Optional<Team> teamObj = teamCollaborationService.getTeamByName(team);
            if (teamObj.isPresent()) {
                return ResponseEntity.ok(teamCollaborationService.getProjectsByTeam(teamObj.get().getId()));
            }
        }
        return ResponseEntity.ok(teamCollaborationService.getAllProjects());
    }

    // Activities
    @GetMapping("/activities")
    public ResponseEntity<List<Activity>> getActivities(@RequestParam(required = false) String team) {
        if (team != null && !team.equals("All Teams")) {
            Optional<Team> teamObj = teamCollaborationService.getTeamByName(team);
            if (teamObj.isPresent()) {
                return ResponseEntity.ok(teamCollaborationService.getActivitiesByTeam(teamObj.get().getId()));
            }
        }
        return ResponseEntity.ok(teamCollaborationService.getAllActivities());
    }

    // Meetings
    @GetMapping("/meetings")
    public ResponseEntity<List<Meeting>> getMeetings(@RequestParam(required = false) String team) {
        if (team != null && !team.equals("All Teams")) {
            Optional<Team> teamObj = teamCollaborationService.getTeamByName(team);
            if (teamObj.isPresent()) {
                return ResponseEntity.ok(teamCollaborationService.getUpcomingMeetingsByTeam(teamObj.get().getId()));
            }
        }
        return ResponseEntity.ok(teamCollaborationService.getAllUpcomingMeetings());
    }

    // Collaboration Schedules
    @GetMapping("/schedules")
    public ResponseEntity<List<CollaborationSchedule>> getSchedules(@RequestParam(required = false) String team) {
        if (team != null && !team.equals("All Teams")) {
            Optional<Team> teamObj = teamCollaborationService.getTeamByName(team);
            if (teamObj.isPresent()) {
                return ResponseEntity.ok(teamCollaborationService.getSchedulesByTeam(teamObj.get().getId()));
            }
        }
        return ResponseEntity.ok(teamCollaborationService.getAllSchedules());
    }

    // Deadlines
    @GetMapping("/deadlines")
    public ResponseEntity<List<Deadline>> getDeadlines(@RequestParam(required = false) String team) {
        if (team != null && !team.equals("All Teams")) {
            Optional<Team> teamObj = teamCollaborationService.getTeamByName(team);
            if (teamObj.isPresent()) {
                return ResponseEntity.ok(teamCollaborationService.getDeadlinesByTeam(teamObj.get().getId()));
            }
        }
        return ResponseEntity.ok(teamCollaborationService.getAllDeadlines());
    }

    // Dashboard Statistics
    @GetMapping("/dashboard-stats")
    public ResponseEntity<Map<String, Object>> getDashboardStats(@RequestParam String team) {
        return ResponseEntity.ok(teamCollaborationService.getDashboardStats(team));
    }
}