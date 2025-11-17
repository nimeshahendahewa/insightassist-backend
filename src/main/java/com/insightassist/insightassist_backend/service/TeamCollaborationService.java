package com.insightassist.insightassist_backend.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.insightassist.insightassist_backend.model.CollaborationSchedule;
import com.insightassist.insightassist_backend.model.Deadline;
import com.insightassist.insightassist_backend.model.Meeting;
import com.insightassist.insightassist_backend.model.Project;
import com.insightassist.insightassist_backend.model.Team;
import com.insightassist.insightassist_backend.model.TeamActivity;
import com.insightassist.insightassist_backend.model.TeamMember;
import com.insightassist.insightassist_backend.repository.CollaborationScheduleRepository;
import com.insightassist.insightassist_backend.repository.DeadlineRepository;
import com.insightassist.insightassist_backend.repository.MeetingRepository;
import com.insightassist.insightassist_backend.repository.ProjectRepository;
import com.insightassist.insightassist_backend.repository.TeamActivityRepository;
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
    private TeamActivityRepository teamActivityRepository;

    @Autowired
    private MeetingRepository meetingRepository;

    @Autowired
    private CollaborationScheduleRepository collaborationScheduleRepository;

    @Autowired
    private DeadlineRepository deadlineRepository;

    // Team Members - Ensure we load user data with profile images
    public List<TeamMember> getTeamMembersByTeam(String teamName) {
        List<TeamMember> members = teamMemberRepository.findByTeamName(teamName);
        // Ensure we load the user data properly
        members.forEach(member -> {
            // This ensures the user data is loaded (profile image included)
            if (member.getUser() != null) {
                member.getUser().getName(); // Trigger lazy loading if needed
            }
        });
        return members;
    }

    public List<TeamMember> getAllTeamMembers() {
        List<TeamMember> members = teamMemberRepository.findAll();
        // Ensure we load the user data properly
        members.forEach(member -> {
            // This ensures the user data is loaded (profile image included)
            if (member.getUser() != null) {
                member.getUser().getName(); // Trigger lazy loading if needed
            }
        });
        return members;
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