package com.example.social.repository;

import com.example.social.domain.FeedItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface FeedItemRepository extends JpaRepository<FeedItem, UUID> {
    List<FeedItem> findByUserId(String userId);
}
