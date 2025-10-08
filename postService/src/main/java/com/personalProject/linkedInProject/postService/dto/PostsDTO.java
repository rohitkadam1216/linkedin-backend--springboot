package com.personalProject.linkedInProject.postService.dto;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Data
public class PostsDTO {

    private long postId;
    private String content;
    private long userId;
    private LocalDateTime createdAt;
}
