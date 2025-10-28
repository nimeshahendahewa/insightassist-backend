package com.insightassist.insightassist_backend.repository;

import com.insightassist.insightassist_backend.model.Deadline;
import com.insightassist.insightassist_backend.model.Team;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DeadlineRepository extends JpaRepository<Deadline, Long> {
    List<Deadline> findByTeam(Team team);
    List<Deadline> findByTeamName(String teamName);
    List<Deadline> findByTeamNameOrderByDeadlineDateAsc(String teamName);
    long countByTeam(Team team);
    long countByTeamAndStatus(Team team, Deadline.DeadlineStatus status);
}