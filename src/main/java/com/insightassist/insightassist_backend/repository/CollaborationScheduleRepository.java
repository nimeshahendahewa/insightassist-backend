package com.insightassist.insightassist_backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.insightassist.insightassist_backend.model.CollaborationSchedule;

@Repository
public interface CollaborationScheduleRepository extends JpaRepository<CollaborationSchedule, Long> {
    List<CollaborationSchedule> findByTeamIdAndStatusOrderByDayOfWeekAsc(Long teamId, CollaborationSchedule.ScheduleStatus status);
    List<CollaborationSchedule> findByTeamId(Long teamId);
}