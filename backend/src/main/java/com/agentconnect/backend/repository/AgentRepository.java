package com.agentconnect.backend.repository;

import com.agentconnect.backend.entity.Agent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AgentRepository extends JpaRepository<Agent, Long> {

    // Search agents by company name (case-insensitive).
    List<Agent> findByCompanyNameContainingIgnoreCase(String companyName);

    // Filter agents by industry (case-insensitive).
    List<Agent> findByIndustryCategoryIgnoreCase(String industryCategory);
}