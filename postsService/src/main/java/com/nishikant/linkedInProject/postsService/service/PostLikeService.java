package com.nishikant.linkedInProject.postsService.service;

import com.nishikant.linkedInProject.postsService.entity.Post;
import com.nishikant.linkedInProject.postsService.entity.PostLike;
import com.nishikant.linkedInProject.postsService.exception.BadRequestException;
import com.nishikant.linkedInProject.postsService.exception.ResourceNotFoundException;
import com.nishikant.linkedInProject.postsService.repository.PostLikeRepository;
import com.nishikant.linkedInProject.postsService.repository.PostRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PostLikeService {

    private final PostLikeRepository postLikeRepository;
    private final PostRepository postRepository;
    private final ModelMapper modelMapper;

    @Transactional
    public void likePost(Long postId) {
        Long userId = 1L;
        log.info("User with Id: {} liking the post with Id: {}", userId, postId);

        Post post = postRepository.findById(postId).orElseThrow( () ->
                new ResourceNotFoundException("Post not found with Id: "+postId));

        boolean hasAlreadyLiked = postLikeRepository.existsByUserIdAndPostId(userId, postId);
        if(hasAlreadyLiked) throw new BadRequestException("You cannot like the post again.");

        PostLike postLike = new PostLike();
        postLike.setPostId(postId);
        postLike.setUserId(userId);
        postLikeRepository.save(postLike);

    }

    @Transactional
    public void unlikePost(Long postId) {
        Long userId = 1L;
        log.info("User with Id: {} unliking the post with Id: {}", userId, postId);

        postRepository.findById(postId).orElseThrow( () ->
                new ResourceNotFoundException("Post not found with Id: "+postId));

        boolean hasAlreadyLiked = postLikeRepository.existsByUserIdAndPostId(userId, postId);

        if(!hasAlreadyLiked) throw new BadRequestException("You cannot unlike the post that you have not liked");

        postLikeRepository.deleteByUserIdAndPostId(userId, postId);
    }
}
