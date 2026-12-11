package com.agentconnect.backend.controller;

import com.agentconnect.backend.service.MatchingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin(origins = "*")
public class MatchingController {

    private final MatchingService matchingService;

    public MatchingController(MatchingService matchingService) {
        this.matchingService = matchingService;
    }

    @GetMapping("/posts/{postId}/matches")
    public List<Map<String, Object>> findMatches(
            @PathVariable Long postId) {

        return matchingService.findMatchingAgents(postId);
    }
}