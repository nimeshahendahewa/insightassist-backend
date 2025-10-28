package com.insightassist.insightassist_backend.repository;

import com.insightassist.insightassist_backend.model.Meeting;
import com.insightassist.insightassist_backend.model.Team;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MeetingRepository extends JpaRepository<Meeting, Long> {
    List<Meeting> findByTeam(Team team);
    List<Meeting> findByTeamName(String teamName);
    List<Meeting> findByTeamNameAndStatusOrderByMeetingDateAsc(String teamName, Meeting.MeetingStatus status);
    long countByTeam(Team team);
    long countByTeamAndStatus(Team team, Meeting.MeetingStatus status);

    // Add this missing method
    long countByStatus(Meeting.MeetingStatus status);
}