package com.insightassist.insightassist_backend.repository;

import com.insightassist.insightassist_backend.model.Team;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface TeamRepository extends JpaRepository<Team, Long> {
    Optional<Team> findByName(String name);
    List<Team> findAllByOrderByNameAsc();
    boolean existsByName(String name);
}