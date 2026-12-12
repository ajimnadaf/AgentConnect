package com.agentconnect.backend.controller;

import com.agentconnect.backend.entity.Agent;
import com.agentconnect.backend.service.AgentService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/agents")
@CrossOrigin(origins = "*")
public class AgentController {

    private final AgentService agentService;

    public AgentController(AgentService agentService) {
        this.agentService = agentService;
    }

    @PostMapping("/register")
    public Agent registerAgent(@RequestBody Agent agent) {
        return agentService.registerAgent(agent);
    }

    @GetMapping
    public List<Agent> getAllAgents() {
        return agentService.getAllAgents();
    }

    @DeleteMapping("/{id}")
    public String deleteAgent(@PathVariable Long id) {
        agentService.deleteAgent(id);
        return "Agent deleted successfully";
    }

    @GetMapping("/search")
    public List<Agent> searchAgents(@RequestParam String company) {
        return agentService.searchAgents(company);
    }

    @GetMapping("/filter")
    public List<Agent> filterAgents(@RequestParam String industry) {
        return agentService.filterAgents(industry);
    }
}