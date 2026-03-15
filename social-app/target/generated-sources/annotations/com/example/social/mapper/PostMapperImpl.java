package com.example.social.mapper;

import com.example.social.domain.Post;
import com.example.social.dto.request.CreatePostRequest;
import com.example.social.dto.response.PostResponseDto;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-15T06:42:23+0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.17 (Eclipse Adoptium)"
)
@Component
public class PostMapperImpl implements PostMapper {

    @Override
    public Post toPost(CreatePostRequest dto) {
        if ( dto == null ) {
            return null;
        }

        Post.PostBuilder post = Post.builder();

        post.userId( dto.userId() );
        post.content( dto.content() );

        return post.build();
    }

    @Override
    public PostResponseDto toPostResponseDto(Post post) {
        if ( post == null ) {
            return null;
        }

        UUID id = null;
        String userId = null;
        String content = null;
        String hashtags = null;
        String status = null;
        LocalDateTime createdAt = null;

        id = post.getId();
        userId = post.getUserId();
        content = post.getContent();
        hashtags = post.getHashtags();
        status = post.getStatus();
        createdAt = post.getCreatedAt();

        PostResponseDto postResponseDto = new PostResponseDto( id, userId, content, hashtags, status, createdAt );

        return postResponseDto;
    }

    @Override
    public List<PostResponseDto> toPostResponseDtoList(List<Post> posts) {
        if ( posts == null ) {
            return null;
        }

        List<PostResponseDto> list = new ArrayList<PostResponseDto>( posts.size() );
        for ( Post post : posts ) {
            list.add( toPostResponseDto( post ) );
        }

        return list;
    }
}
