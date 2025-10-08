package com.personalProject.linkedInProject.postService.repository;

import com.personalProject.linkedInProject.postService.entity.LikePostsEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LikePostsRepository extends JpaRepository<LikePostsEntity , Long> {
    public LikePostsEntity findByPostIdAndUserId(Long postId, Long userId);

    void deleteByPostIdAndUserId(Long postId, Long userId);
}
