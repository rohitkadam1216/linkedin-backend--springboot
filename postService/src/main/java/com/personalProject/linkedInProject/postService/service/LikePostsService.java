package com.personalProject.linkedInProject.postService.service;

import com.personalProject.linkedInProject.postService.entity.LikePostsEntity;
import com.personalProject.linkedInProject.postService.entity.PostsEntity;
import com.personalProject.linkedInProject.postService.exception.BadRequestException;
import com.personalProject.linkedInProject.postService.exception.ResourceNotfoundException;
import com.personalProject.linkedInProject.postService.repository.LikePostsRepository;
import com.personalProject.linkedInProject.postService.repository.PostsRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class LikePostsService {

    private final LikePostsRepository likePostsRepository;
    private final PostsRepository postsRepository;

    @Transactional
    public void likePost(Long postId ,Long userId) {

        PostsEntity postsEntity = postsRepository.findById(postId).orElseThrow(() -> new ResourceNotfoundException("Post with id:"+ postId +" Not found"));
        LikePostsEntity likePostsEntity = likePostsRepository.findByPostIdAndUserId(postId,userId);

        if(likePostsEntity != null){
            throw new BadRequestException("You can't like the post which is already liked");
        }

        LikePostsEntity newLikePost = LikePostsEntity.builder().
                userId(userId).
                postId(postId).
                build();
//            LikePostsEntity newLikePost = new LikePostsEntity();
//            newLikePost.setPostId(postId);
//            newLikePost.setUserId(userId);


        likePostsRepository.save(newLikePost);

    }

    @Transactional
    public void disLikePost(Long postId, Long userId) {

        PostsEntity postsEntity = postsRepository.findById(postId).orElseThrow(() -> new ResourceNotfoundException("Post with id:"+ postId +" Not found"));
        LikePostsEntity likePostsEntity = likePostsRepository.findByPostIdAndUserId(postId,userId);

        if(likePostsEntity == null){
            throw new BadRequestException("You can't dislike the post without liking it");
        }

        likePostsRepository.deleteByPostIdAndUserId(postId , userId);
    }
}
