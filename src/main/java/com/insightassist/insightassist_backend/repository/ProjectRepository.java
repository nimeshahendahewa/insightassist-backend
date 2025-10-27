package com.insightassist.insightassist_backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.insightassist.insightassist_backend.model.Project;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {
    List<Project> findByTeamId(Long teamId);
    List<Project> findByStatus(Project.ProjectStatus status);
    
    @Query("SELECT COUNT(p) FROM Project p WHERE p.team.id = :teamId")
    Long countByTeamId(Long teamId);
    
    @Query("SELECT COUNT(p) FROM Project p")
    Long countAllProjects();
}
