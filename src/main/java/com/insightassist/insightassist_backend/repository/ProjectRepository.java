package com.insightassist.insightassist_backend.repository;

import com.insightassist.insightassist_backend.model.Project;
import com.insightassist.insightassist_backend.model.Team;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {
    List<Project> findByTeam(Team team);
    List<Project> findByTeamName(String teamName);
    List<Project> findByStatus(Project.ProjectStatus status);
    long countByTeam(Team team);
    long countByTeamAndStatus(Team team, Project.ProjectStatus status);


}