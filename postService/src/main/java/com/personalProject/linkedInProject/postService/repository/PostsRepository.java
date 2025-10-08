package com.personalProject.linkedInProject.postService.repository;

import com.personalProject.linkedInProject.postService.entity.PostsEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PostsRepository extends JpaRepository<PostsEntity , Long> {
}
