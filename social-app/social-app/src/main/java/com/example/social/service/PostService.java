package com.example.social.service;

import com.example.social.dto.request.CreatePostRequest;
import com.example.social.dto.response.PostResponseDto;
import com.example.social.domain.Post;
import com.example.social.event.PostCreatedEvent;
import com.example.social.exception.PostNotFoundException;
import com.example.social.kafka.producer.PostEventPublisher;
import com.example.social.mapper.PostMapper;
import com.example.social.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class PostService {

    private final PostRepository postRepository;
    private final PostEventPublisher postEventPublisher;
    private final PostMapper postMapper;

    public PostResponseDto createPost(CreatePostRequest dto) {

        Post post = Post.builder()
                .userId(dto.userId())
                .content(dto.content())
                .build();

        postRepository.save(post);

        PostCreatedEvent event = new PostCreatedEvent(
                post.getId(),
                post.getUserId(),
                post.getContent(),
                List.of(),
                post.getCreatedAt()
        );

        postEventPublisher.publish(event);

        return postMapper.toPostResponseDto(post);
    }

    public PostResponseDto getPostById(String postId) {
        Post post = postRepository.findById(UUID.fromString(postId))
                .orElseThrow(() ->
                        new PostNotFoundException("Post not found with id: " + postId));
        return postMapper.toPostResponseDto(post);
    }

    public List<PostResponseDto> getAllPosts() {
        List<Post> posts = postRepository.findAll();
        return postMapper.toPostResponseDtoList(posts);
    }

    public PostResponseDto updatePost(String postId, CreatePostRequest dto) {
        Post existingPost = postRepository.findById(UUID.fromString(postId))
                .orElseThrow(() ->
                        new PostNotFoundException("Post not found with id: " + postId));

        existingPost.setContent(dto.content());

        postRepository.save(existingPost);

        return postMapper.toPostResponseDto(existingPost);
    }

    public void deletePost(String postId) {
        Post post = postRepository.findById(UUID.fromString(postId))
                .orElseThrow(() ->
                        new PostNotFoundException("Post not found with id: " + postId));
        postRepository.delete(post);
    }
}