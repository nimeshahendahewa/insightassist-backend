package com.insightassist.insightassist_backend.repository;

import com.insightassist.insightassist_backend.model.CollaborationSchedule;
import com.insightassist.insightassist_backend.model.Team;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CollaborationScheduleRepository extends JpaRepository<CollaborationSchedule, Long> {
    List<CollaborationSchedule> findByTeam(Team team);
    List<CollaborationSchedule> findByTeamName(String teamName);
    List<CollaborationSchedule> findByTeamNameAndStatus(String teamName, CollaborationSchedule.ScheduleStatus status);
    long countByTeam(Team team);
}