package com.personalProject.linkedInProject.postService.controller;


import com.personalProject.linkedInProject.postService.service.LikePostsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/likes")
public class PostsLikeController {

    private final LikePostsService likePostsService;

    @PostMapping("/{postId}")
    public ResponseEntity<Void> likePost (@PathVariable Long postId){
        Long userId = 1L;
        likePostsService.likePost(postId , userId);
        return new ResponseEntity<>(null, HttpStatus.NO_CONTENT);
    }

    @DeleteMapping("/{postId}")
    public ResponseEntity<Void> disLikePost (@PathVariable Long postId){
        Long userId = 1L;
        likePostsService.disLikePost(postId , userId);
        return new ResponseEntity<>(null , HttpStatus.NO_CONTENT);
    }

}
