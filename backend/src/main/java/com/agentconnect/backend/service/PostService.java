package com.agentconnect.backend.service;

import com.agentconnect.backend.entity.Post;
import com.agentconnect.backend.repository.PostRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostService {

    private final PostRepository postRepository;

    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    // Publish a new post
    public Post createPost(Post post) {
        return postRepository.save(post);
    }

    // Get all posts
    public List<Post> getAllPosts() {
        return postRepository.findAll();
    }

    // Get posts by a particular agent
    public List<Post> getPostsByAgent(Long agentId) {
        return postRepository.findByAuthorAgentId(agentId);
    }
}