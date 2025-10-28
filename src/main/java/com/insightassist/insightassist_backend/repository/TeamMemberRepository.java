package com.insightassist.insightassist_backend.repository;

import com.insightassist.insightassist_backend.model.Team;
import com.insightassist.insightassist_backend.model.TeamMember;
import com.insightassist.insightassist_backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface TeamMemberRepository extends JpaRepository<TeamMember, Long> {
    List<TeamMember> findByTeam(Team team);
    List<TeamMember> findByTeamName(String teamName);
    List<TeamMember> findByUser(User user);
    Optional<TeamMember> findByUserAndTeam(User user, Team team);
    boolean existsByUserAndTeam(User user, Team team);
    long countByTeam(Team team);
}