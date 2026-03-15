package com.example.social.kafka.producer;

import com.example.social.event.PostCreatedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class PostEventPublisher {

    private static final Logger log = LoggerFactory.getLogger(PostEventPublisher.class);

    private final KafkaTemplate<String, PostCreatedEvent> kafkaTemplate;

    public PostEventPublisher(KafkaTemplate<String, PostCreatedEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publish(PostCreatedEvent event) {
        kafkaTemplate.send("posts", event.postId().toString(), event);
        log.info("Published event to topic 'posts' for postId: {}", event.postId());
    }
}
