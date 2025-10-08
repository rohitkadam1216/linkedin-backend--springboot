package com.personalProject.linkedInProject.postService.controller;


import com.personalProject.linkedInProject.postService.auth.AuthContextHolder;
import com.personalProject.linkedInProject.postService.client.ConnectionServiceClient;
import com.personalProject.linkedInProject.postService.dto.ConnectionNodeDto;
import com.personalProject.linkedInProject.postService.dto.CreatePostsRequestDTO;
import com.personalProject.linkedInProject.postService.dto.PostsDTO;
import com.personalProject.linkedInProject.postService.service.PostsService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/core")
public class PostsController {

    private final PostsService postsService;

    @PostMapping
    public ResponseEntity<PostsDTO> createPost (@RequestBody CreatePostsRequestDTO postsDTO){
        PostsDTO postsDTO1 = postsService.createPost(postsDTO , 1L);
        return new ResponseEntity<>(postsDTO1 , HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PostsDTO> getPostById(@PathVariable Long id) {
        PostsDTO post = postsService.getPostById(id);
        return ResponseEntity.ok(post);
    }

    // GET all
    @GetMapping
    public ResponseEntity<List<PostsDTO>> getAllPosts(@RequestHeader("X-user-id") Long userId) {
        List<PostsDTO> posts = postsService.getAllPosts();
        return ResponseEntity.ok(posts);
    }

    // DELETE by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePostById(@PathVariable Long id) {
        postsService.deletePostById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }


}
