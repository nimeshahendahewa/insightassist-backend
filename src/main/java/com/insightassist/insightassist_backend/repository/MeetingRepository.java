package com.insightassist.insightassist_backend.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.insightassist.insightassist_backend.model.Meeting;

@Repository
public interface MeetingRepository extends JpaRepository<Meeting, Long> {
    List<Meeting> findByTeamIdOrderByMeetingDateAsc(Long teamId);
    List<Meeting> findByMeetingDateGreaterThanEqualOrderByMeetingDateAsc(LocalDate date);
    
    @Query("SELECT COUNT(m) FROM Meeting m WHERE m.team.id = :teamId AND m.status = 'SCHEDULED'")
    Long countUpcomingByTeamId(Long teamId);
}