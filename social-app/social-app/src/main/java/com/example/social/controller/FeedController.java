package com.example.social.controller;

import com.example.social.domain.FeedItem;
import com.example.social.repository.FeedItemRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/feed")
@Tag(name = "Feed", description = "News feed")
public class FeedController {

    private final FeedItemRepository feedItemRepository;

    public FeedController(FeedItemRepository feedItemRepository) {
        this.feedItemRepository = feedItemRepository;
    }

    @Operation(summary = "Get a user's feed")
    @ApiResponse(responseCode = "200", description = "Feed successfully returned")
    @GetMapping
    public ResponseEntity<List<FeedItem>> getFeed(
            @Parameter(description = "User ID", example = "user-1")
            @RequestParam String userId) {
        return ResponseEntity.ok(feedItemRepository.findByUserId(userId));
    }
}