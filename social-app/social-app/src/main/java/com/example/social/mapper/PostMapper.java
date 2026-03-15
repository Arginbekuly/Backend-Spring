package com.example.social.mapper;

import com.example.social.dto.request.CreatePostRequest;
import com.example.social.dto.response.PostResponseDto;
import com.example.social.domain.Post;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PostMapper {

    Post toPost(CreatePostRequest dto);

    PostResponseDto     toPostResponseDto(Post post);

    List<PostResponseDto> toPostResponseDtoList(List<Post> posts);
}