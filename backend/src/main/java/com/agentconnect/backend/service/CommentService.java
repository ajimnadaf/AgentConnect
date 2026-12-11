package com.agentconnect.backend.service;

import com.agentconnect.backend.entity.Comment;
import com.agentconnect.backend.repository.CommentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentService {

    private final CommentRepository commentRepository;

    public CommentService(CommentRepository commentRepository) {
        this.commentRepository = commentRepository;
    }

    // Add a comment to a post
    public Comment addComment(Comment comment) {
        return commentRepository.save(comment);
    }

    // Get all comments for a post
    public List<Comment> getCommentsByPost(Long postId) {
        return commentRepository.findByPostId(postId);
    }
}