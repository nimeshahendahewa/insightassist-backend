package com.insightassist.insightassist_backend.service;

import com.insightassist.insightassist_backend.model.*;
import com.insightassist.insightassist_backend.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class TeamCollaborationService {

    @Autowired
    private TeamRepository teamRepository;

    @Autowired
    private TeamMemberRepository teamMemberRepository;

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private TeamActivityRepository teamActivityRepository;

    @Autowired
    private MeetingRepository meetingRepository;

    @Autowired
    private CollaborationScheduleRepository collaborationScheduleRepository;

    @Autowired
    private DeadlineRepository deadlineRepository;

    // Team Members
    public List<TeamMember> getTeamMembersByTeam(String teamName) {
        return teamMemberRepository.findByTeamName(teamName);
    }

    public List<TeamMember> getAllTeamMembers() {
        return teamMemberRepository.findAll();
    }

    // Projects
    public List<Project> getProjectsByTeam(String teamName) {
        return projectRepository.findByTeamName(teamName);
    }

    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    // Team Activities
    public List<TeamActivity> getTeamActivitiesByTeam(String teamName) {
        return teamActivityRepository.findByTeamNameOrderByTimestampDesc(teamName);
    }

    public List<TeamActivity> getAllTeamActivities() {
        return teamActivityRepository.findAll();
    }

    // Meetings
    public List<Meeting> getMeetingsByTeam(String teamName) {
        return meetingRepository.findByTeamNameAndStatusOrderByMeetingDateAsc(teamName, Meeting.MeetingStatus.SCHEDULED);
    }

    public List<Meeting> getAllMeetings() {
        return meetingRepository.findAll();
    }

    // Collaboration Schedules
    public List<CollaborationSchedule> getCollaborationSchedulesByTeam(String teamName) {
        return collaborationScheduleRepository.findByTeamNameAndStatus(teamName, CollaborationSchedule.ScheduleStatus.ACTIVE);
    }

    public List<CollaborationSchedule> getAllCollaborationSchedules() {
        return collaborationScheduleRepository.findAll();
    }

    // Deadlines
    public List<Deadline> getDeadlinesByTeam(String teamName) {
        return deadlineRepository.findByTeamNameOrderByDeadlineDateAsc(teamName);
    }

    public List<Deadline> getAllDeadlines() {
        return deadlineRepository.findAll();
    }

    // Dashboard Statistics
    public Map<String, Object> getTeamCollaborationStats(String teamName) {
        Map<String, Object> stats = new HashMap<>();
        Optional<Team> team = teamRepository.findByName(teamName);

        if (team.isPresent()) {
            Team teamObj = team.get();

            stats.put("teamCount", teamMemberRepository.countByTeam(teamObj));
            stats.put("projectsCount", projectRepository.countByTeam(teamObj));
            stats.put("activitiesCount", teamActivityRepository.countByTeam(teamObj));
            stats.put("meetingsCount", meetingRepository.countByTeamAndStatus(teamObj, Meeting.MeetingStatus.SCHEDULED));
            stats.put("deadlinesCount", deadlineRepository.countByTeam(teamObj));
        } else {
            // All teams stats
            List<Team> allTeams = teamRepository.findAll();
            stats.put("teamCount", teamMemberRepository.count());
            stats.put("projectsCount", projectRepository.count());
            stats.put("activitiesCount", teamActivityRepository.count());
            stats.put("meetingsCount", meetingRepository.countByStatus(Meeting.MeetingStatus.SCHEDULED));
            stats.put("deadlinesCount", deadlineRepository.count());
        }

        return stats;
    }

    public Map<String, Object> getAllTeamsStats() {
        Map<String, Object> stats = new HashMap<>();

        stats.put("teamCount", teamMemberRepository.count());
        stats.put("projectsCount", projectRepository.count());
        stats.put("activitiesCount", teamActivityRepository.count());
        stats.put("meetingsCount", meetingRepository.countByStatus(Meeting.MeetingStatus.SCHEDULED));
        stats.put("deadlinesCount", deadlineRepository.count());

        return stats;
    }
}