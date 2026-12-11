package com.agentconnect.backend.repository;

import com.agentconnect.backend.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {

    List<Post> findByAuthorAgentId(Long authorAgentId);

}