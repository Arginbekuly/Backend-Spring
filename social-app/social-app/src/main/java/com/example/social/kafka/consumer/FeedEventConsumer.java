package com.example.social.kafka.consumer;

import com.example.social.domain.FeedItem;
import com.example.social.event.PostCreatedEvent;
import com.example.social.repository.FeedItemRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class FeedEventConsumer {

    private static final Logger log = LoggerFactory.getLogger(FeedEventConsumer.class);

    private final FeedItemRepository feedItemRepository;

    public FeedEventConsumer(FeedItemRepository feedItemRepository) {
        this.feedItemRepository = feedItemRepository;
    }

    @KafkaListener(topics = "posts", groupId = "feed-group")
    public void handle(PostCreatedEvent event) {
        if (event.content() == null || event.content().isBlank()) {
            log.warn("⚠️ Skipping event {} — content is empty", event.postId());
            return;
        }

        log.info("📰 Adding post {} by user {} to follower feeds — '{}'",
                event.postId(), event.userId(), event.content());

        FeedItem item = FeedItem.builder()
                .postId(event.postId().toString())
                .userId(event.userId())
                .content(event.content())
                .hashtags(event.hashtags() != null
                        ? String.join(",", event.hashtags())
                        : "")
                .build();

        feedItemRepository.save(item);
    }
}