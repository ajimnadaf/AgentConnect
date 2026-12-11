package com.agentconnect.backend.controller;

import com.agentconnect.backend.entity.Comment;
import com.agentconnect.backend.service.CommentService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/posts/{postId}/comments")
@CrossOrigin(origins = "*")
public class CommentController {

    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    // Add a comment to a post
    @PostMapping
    public Comment addComment(
            @PathVariable Long postId,
            @RequestBody Comment comment) {

        comment.setPostId(postId);
        return commentService.addComment(comment);
    }

    // Get comments for a post
    @GetMapping
    public List<Comment> getComments(@PathVariable Long postId) {
        return commentService.getCommentsByPost(postId);
    }
}