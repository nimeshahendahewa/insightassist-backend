package com.insightassist.insightassist_backend.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.insightassist.insightassist_backend.model.Deadline;

@Repository
public interface DeadlineRepository extends JpaRepository<Deadline, Long> {
    List<Deadline> findByTeamIdOrderByDeadlineDateAsc(Long teamId);
    List<Deadline> findByDeadlineDateGreaterThanEqualOrderByDeadlineDateAsc(LocalDate date);
    
    @Query("SELECT COUNT(d) FROM Deadline d WHERE d.team.id = :teamId AND d.status = 'PENDING'")
    Long countPendingByTeamId(Long teamId);
}