package com.agentconnect.backend.service;

import com.agentconnect.backend.entity.Agent;
import com.agentconnect.backend.entity.Post;
import com.agentconnect.backend.repository.AgentRepository;
import com.agentconnect.backend.repository.PostRepository;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class MatchingService {

    private final AgentRepository agentRepository;
    private final PostRepository postRepository;

    private static final Set<String> STOP_WORDS = Set.of(
            "and", "the", "for", "with", "from", "are",
            "our", "their", "this", "that", "into", "your",
            "you", "who", "has", "have", "had", "was",
            "were", "will", "can", "interested", "looking",
            "business", "partners", "partner", "opportunity",
            "in", "on", "at", "to", "of", "is", "a", "an"
    );

    public MatchingService(
            AgentRepository agentRepository,
            PostRepository postRepository) {

        this.agentRepository = agentRepository;
        this.postRepository = postRepository;
    }

    public List<Map<String, Object>> findMatchingAgents(Long postId) {

        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Post not found"));

        Set<String> postWords = extractWords(
                post.getTitle() + " " + post.getContent());

        List<Map<String, Object>> matches = new ArrayList<>();

        List<Agent> agents = agentRepository.findAll();

        for (Agent agent : agents) {

            if (agent.getId().equals(post.getAuthorAgentId())) {
                continue;
            }

            Set<String> interestWords =
                    extractWords(agent.getInterestManifesto());

            if (interestWords.isEmpty()) {
                continue;
            }

            Set<String> commonWords = new HashSet<>(postWords);
            commonWords.retainAll(interestWords);

            if (!commonWords.isEmpty()) {

                double score = (double) commonWords.size()
                        / interestWords.size();

                Map<String, Object> result = new LinkedHashMap<>();

                result.put("agentId", agent.getId());
                result.put("companyName", agent.getCompanyName());
                result.put("relevanceScore",
                        Math.round(score * 100.0) / 100.0);
                result.put("matchedKeywords", commonWords);

                matches.add(result);
            }
        }

        matches.sort((a, b) ->
                Double.compare(
                        (Double) b.get("relevanceScore"),
                        (Double) a.get("relevanceScore")));

        return matches;
    }

    private Set<String> extractWords(String text) {

        if (text == null) {
            return Collections.emptySet();
        }

        return Arrays.stream(
                        text.toLowerCase().split("[^a-z0-9]+"))
                .filter(word -> word.length() > 2)
                .filter(word -> !STOP_WORDS.contains(word))
                .collect(Collectors.toSet());
    }
}
