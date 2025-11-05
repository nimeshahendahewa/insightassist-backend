package com.insightassist.insightassist_backend.repository;

import com.insightassist.insightassist_backend.model.Team;
import com.insightassist.insightassist_backend.model.TeamActivity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TeamActivityRepository extends JpaRepository<TeamActivity, Long> {
    List<TeamActivity> findByTeam(Team team);
    List<TeamActivity> findByTeamName(String teamName);
    List<TeamActivity> findByTeamNameOrderByTimestampDesc(String teamName);
    long countByTeam(Team team);
}

