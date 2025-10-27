package com.insightassist.insightassist_backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.insightassist.insightassist_backend.model.Activity;

@Repository
public interface ActivityRepository extends JpaRepository<Activity, Long> {
    List<Activity> findByTeamIdOrderByCreatedAtDesc(Long teamId);
    List<Activity> findAllByOrderByCreatedAtDesc();
    
    @Query("SELECT COUNT(a) FROM Activity a WHERE a.team.id = :teamId")
    Long countByTeamId(Long teamId);
}