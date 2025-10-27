package com.insightassist.insightassist_backend.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.insightassist.insightassist_backend.model.Team;

@Repository
public interface TeamRepository extends JpaRepository<Team, Long> {
    Optional<Team> findByName(String name);
    List<Team> findAllByOrderByNameAsc();
    
    @Query("SELECT COUNT(t) FROM Team t")
    Long countAllTeams();
}