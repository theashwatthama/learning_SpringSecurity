package com.SpringSecurity.SecurityPractice.services;

import com.SpringSecurity.SecurityPractice.dto.PostDTO;

import java.util.List;

public interface PostService {

    List<PostDTO> getAllPosts();

    PostDTO createNewPost(PostDTO inputPost);

    PostDTO getPostById(Long postId);
}
