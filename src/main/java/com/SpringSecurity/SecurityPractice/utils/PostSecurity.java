package com.SpringSecurity.SecurityPractice.utils;


import com.SpringSecurity.SecurityPractice.dto.PostDTO;
import com.SpringSecurity.SecurityPractice.entities.PostEntity;
import com.SpringSecurity.SecurityPractice.entities.User;
import com.SpringSecurity.SecurityPractice.services.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostSecurity {

    private final PostService postService;

    public boolean isOwnerOfPost(Long id){
         User user = (User)SecurityContextHolder.getContext().getAuthentication().getPrincipal();
         PostDTO post = postService.getPostById(id);
         return post.getAuthor().getId().equals(user.getId());

    }
}
