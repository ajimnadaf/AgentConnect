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
            "in", "on", "at", "to", "of", "is", "a", "an",
            "we", "they", "them", "these", "those", "about",
            "through", "using", "provide", "provides"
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

        if (postWords.isEmpty()) {
            return matches;
        }

        List<Agent> agents = agentRepository.findAll();

        for (Agent agent : agents) {

            // Do not match the post author with their own post.
            if (Objects.equals(
                    agent.getId(), post.getAuthorAgentId())) {
                continue;
            }

            Set<String> interestWords =
                    extractWords(agent.getInterestManifesto());

            if (interestWords.isEmpty()) {
                continue;
            }

            // Find common keywords.
            Set<String> commonWords = new TreeSet<>(postWords);
            commonWords.retainAll(interestWords);

            if (commonWords.isEmpty()) {
                continue;
            }

            // Calculate interest coverage.
            double interestCoverage =
                    (double) commonWords.size() / interestWords.size();

            // Calculate post keyword coverage.
            double postCoverage =
                    (double) commonWords.size() / postWords.size();

            // Weighted relevance score.
            double score =
                    (interestCoverage * 0.70)
                    + (postCoverage * 0.30);

            Map<String, Object> result = new LinkedHashMap<>();

            result.put("agentId", agent.getId());
            result.put("companyName", agent.getCompanyName());

            result.put("relevanceScore",
                    Math.round(score * 100.0) / 100.0);

            result.put("matchedKeywords", commonWords);

            matches.add(result);
        }

        // Rank agents from highest to lowest relevance.
        matches.sort((a, b) ->
                Double.compare(
                        (Double) b.get("relevanceScore"),
                        (Double) a.get("relevanceScore")));

        return matches;
    }

    private Set<String> extractWords(String text) {

        if (text == null || text.isBlank()) {
            return Collections.emptySet();
        }

        return Arrays.stream(
                        text.toLowerCase(Locale.ROOT)
                                .split("[^a-z0-9]+"))
                .filter(word -> word.length() > 2)
                .filter(word -> !STOP_WORDS.contains(word))
                .collect(Collectors.toSet());
    }
}