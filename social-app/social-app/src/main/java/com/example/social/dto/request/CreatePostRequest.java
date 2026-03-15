package com.example.social.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreatePostRequest(

        @Schema(description = "User ID", example = "user-1")
        @NotBlank(message = "userId must not be blank")
        String userId,

        @Schema(description = "Post text, maximum 280 characters", example = "Hello Kafka!")
        @NotBlank(message = "content must not be blank")
        @Size(max = 280, message = "content must not exceed 280 characters")
        String content,

        @Schema(description = "Comma-separated list of hashtags", example = "kafka,spring,java")
        @NotBlank(message = "hashtags must not be blank")
        String hashtags
) {}