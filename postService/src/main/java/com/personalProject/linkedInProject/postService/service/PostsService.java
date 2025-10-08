package com.personalProject.linkedInProject.postService.service;

import com.personalProject.linkedInProject.postService.auth.AuthContextHolder;
import com.personalProject.linkedInProject.postService.client.ConnectionServiceClient;
import com.personalProject.linkedInProject.postService.dto.ConnectionNodeDto;
import com.personalProject.linkedInProject.postService.dto.CreatePostsRequestDTO;
import com.personalProject.linkedInProject.postService.dto.PostsDTO;
import com.personalProject.linkedInProject.postService.entity.PostsEntity;
import com.personalProject.linkedInProject.postService.exception.ResourceNotfoundException;
import com.personalProject.linkedInProject.postService.repository.PostsRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PostsService {

    private final ModelMapper modelMapper;
    private final PostsRepository postsRepository;
    private final ConnectionServiceClient connectionServiceClient;


    public PostsDTO createPost(CreatePostsRequestDTO postsDTO , Long userId) {
        PostsEntity postsEntity = modelMapper.map(postsDTO , PostsEntity.class);
        postsEntity.setUserId(userId);
        postsRepository.save(postsEntity);
        return modelMapper.map( postsEntity, PostsDTO.class);
    }

    public PostsDTO getPostById(Long id) {

        PostsEntity post = postsRepository.findById(id)
                .orElseThrow(() -> new ResourceNotfoundException("Post not found with ID: " + id));
        Long userId = AuthContextHolder.getUserId();
        List<ConnectionNodeDto> connectionNodeDtos = connectionServiceClient.getAllFirstDegConnection(userId);

        return modelMapper.map(post, PostsDTO.class);
    }

    public List<PostsDTO> getAllPosts() {
        List<PostsEntity> posts = postsRepository.findAll();
        return posts.stream()
                .map(post -> modelMapper.map(post, PostsDTO.class))
                .collect(Collectors.toList());
    }

    public void deletePostById(Long id) {
        if (!postsRepository.existsById(id)) {
            throw new RuntimeException("Post not found with ID: " + id);
        }
        postsRepository.deleteById(id);
    }
}
