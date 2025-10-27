// TeamCollaborationService.java
package com.insightassist.insightassist_backend.service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.insightassist.insightassist_backend.model.Activity;
import com.insightassist.insightassist_backend.model.CollaborationSchedule;
import com.insightassist.insightassist_backend.model.Deadline;
import com.insightassist.insightassist_backend.model.Meeting;
import com.insightassist.insightassist_backend.model.Project;
import com.insightassist.insightassist_backend.model.Team;
import com.insightassist.insightassist_backend.model.TeamMember;
import com.insightassist.insightassist_backend.repository.ActivityRepository;
import com.insightassist.insightassist_backend.repository.CollaborationScheduleRepository;
import com.insightassist.insightassist_backend.repository.DeadlineRepository;
import com.insightassist.insightassist_backend.repository.MeetingRepository;
import com.insightassist.insightassist_backend.repository.ProjectRepository;
import com.insightassist.insightassist_backend.repository.TeamMemberRepository;
import com.insightassist.insightassist_backend.repository.TeamRepository;

@Service
public class TeamCollaborationService {

    @Autowired
    private TeamRepository teamRepository;

    @Autowired
    private TeamMemberRepository teamMemberRepository;

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private ActivityRepository activityRepository;

    @Autowired
    private MeetingRepository meetingRepository;

    @Autowired
    private CollaborationScheduleRepository collaborationScheduleRepository;

    @Autowired
    private DeadlineRepository deadlineRepository;

    // Team methods
    public List<Team> getAllTeams() {
        return teamRepository.findAllByOrderByNameAsc();
    }

    public Optional<Team> getTeamById(Long id) {
        return teamRepository.findById(id);
    }

    public Optional<Team> getTeamByName(String name) {
        return teamRepository.findByName(name);
    }

    // Team Member methods
    public List<TeamMember> getTeamMembersByTeam(Long teamId) {
        return teamMemberRepository.findByTeamId(teamId);
    }

    public List<TeamMember> getAllTeamMembers() {
        return teamMemberRepository.findAll();
    }

    // Project methods
    public List<Project> getProjectsByTeam(Long teamId) {
        return projectRepository.findByTeamId(teamId);
    }

    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    // Activity methods
    public List<Activity> getActivitiesByTeam(Long teamId) {
        return activityRepository.findByTeamIdOrderByCreatedAtDesc(teamId);
    }

    public List<Activity> getAllActivities() {
        return activityRepository.findAllByOrderByCreatedAtDesc();
    }

    // Meeting methods
    public List<Meeting> getUpcomingMeetingsByTeam(Long teamId) {
        return meetingRepository.findByTeamIdOrderByMeetingDateAsc(teamId);
    }

    public List<Meeting> getAllUpcomingMeetings() {
        return meetingRepository.findByMeetingDateGreaterThanEqualOrderByMeetingDateAsc(LocalDate.now());
    }

    // Collaboration Schedule methods
    public List<CollaborationSchedule> getSchedulesByTeam(Long teamId) {
        return collaborationScheduleRepository.findByTeamIdAndStatusOrderByDayOfWeekAsc(
            teamId, CollaborationSchedule.ScheduleStatus.ACTIVE);
    }

    public List<CollaborationSchedule> getAllSchedules() {
        return collaborationScheduleRepository.findAll();
    }

    // Deadline methods
    public List<Deadline> getDeadlinesByTeam(Long teamId) {
        return deadlineRepository.findByTeamIdOrderByDeadlineDateAsc(teamId);
    }

    public List<Deadline> getAllDeadlines() {
        return deadlineRepository.findByDeadlineDateGreaterThanEqualOrderByDeadlineDateAsc(LocalDate.now());
    }

    // Dashboard statistics
    public Map<String, Object> getDashboardStats(String teamFilter) {
        Map<String, Object> stats = new HashMap<>();

        if ("All Teams".equals(teamFilter)) {
            stats.put("teamCount", teamRepository.countAllTeams());
            stats.put("projectsCount", projectRepository.countAllProjects());
            stats.put("activitiesCount", activityRepository.count());
            stats.put("meetingsCount", meetingRepository.countUpcomingByTeamId(null));
            stats.put("deadlinesCount", deadlineRepository.countPendingByTeamId(null));
        } else {
            Optional<Team> team = teamRepository.findByName(teamFilter);
            if (team.isPresent()) {
                Long teamId = team.get().getId();
                stats.put("teamCount", teamMemberRepository.countByTeamId(teamId));
                stats.put("projectsCount", projectRepository.countByTeamId(teamId));
                stats.put("activitiesCount", activityRepository.countByTeamId(teamId));
                stats.put("meetingsCount", meetingRepository.countUpcomingByTeamId(teamId));
                stats.put("deadlinesCount", deadlineRepository.countPendingByTeamId(teamId));
            } else {
                // Default values if team not found
                stats.put("teamCount", 0L);
                stats.put("projectsCount", 0L);
                stats.put("activitiesCount", 0L);
                stats.put("meetingsCount", 0L);
                stats.put("deadlinesCount", 0L);
            }
        }

        return stats;
    }
}