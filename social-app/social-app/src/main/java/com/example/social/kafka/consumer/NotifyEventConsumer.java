package com.example.social.kafka.consumer;

import com.example.social.domain.Notification;
import com.example.social.event.PostCreatedEvent;
import com.example.social.repository.NotificationRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class NotifyEventConsumer {

    private static final Logger log = LoggerFactory.getLogger(NotifyEventConsumer.class);

    private final NotificationRepository notificationRepository;

    public NotifyEventConsumer(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    @KafkaListener(topics = "posts", groupId = "notification-group")
    public void handle(PostCreatedEvent event) {
        log.info("🔔 Sending push notification to followers of user {} — new post {}",
                event.userId(), event.postId());

        Notification notification = Notification.builder()
                .postId(event.postId().toString())
                .userId(event.userId())
                .message("User " + event.userId() + " published: " + event.content())
                .build();

        notificationRepository.save(notification);
    }
}