package com.insightassist.insightassist_backend.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.insightassist.insightassist_backend.model.Team;
import com.insightassist.insightassist_backend.repository.TeamRepository;

@Service
public class TeamService {

    @Autowired
    private TeamRepository teamRepository;

    public List<Team> getAllTeams() {
        return teamRepository.findAllByOrderByNameAsc();
    }

    public Optional<Team> getTeamById(Long id) {
        return teamRepository.findById(id);
    }

    public Optional<Team> getTeamByName(String name) {
        return teamRepository.findByName(name);
    }

    public Team createTeam(Team team) {
        return teamRepository.save(team);
    }

    public boolean teamExists(String name) {
        return teamRepository.existsByName(name);
    }
}

