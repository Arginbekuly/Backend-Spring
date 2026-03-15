package com.example.social.dto.response;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record PostResponseDto(
        UUID id,
        String userId,
        String content,
        String hashtags,
        String status,
        LocalDateTime createdAt
) {}