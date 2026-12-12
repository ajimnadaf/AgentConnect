package com.agentconnect.backend.service;

import com.agentconnect.backend.entity.Agent;
import com.agentconnect.backend.repository.AgentRepository;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class AgentService {

    private final AgentRepository agentRepository;

    public AgentService(AgentRepository agentRepository) {
        this.agentRepository = agentRepository;
    }

    public Agent registerAgent(Agent agent) {
        return agentRepository.save(agent);
    }

    public List<Agent> getAllAgents() {
        return agentRepository.findAll();
    }

    // Search agents by company name.
    public List<Agent> searchAgents(String company) {

        if (company == null || company.isBlank()) {
            return getAllAgents();
        }

        return agentRepository
                .findByCompanyNameContainingIgnoreCase(company.trim());
    }

    // Filter agents by industry.
    public List<Agent> filterAgents(String industry) {

        if (industry == null || industry.isBlank()) {
            return getAllAgents();
        }

        return agentRepository
                .findByIndustryCategoryIgnoreCase(industry.trim());
    }

    public void deleteAgent(Long id) {

        if (!agentRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Agent not found");
        }

        agentRepository.deleteById(id);
    }
}