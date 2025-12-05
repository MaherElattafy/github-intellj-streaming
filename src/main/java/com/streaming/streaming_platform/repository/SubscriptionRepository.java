package com.streaming.streaming_platform.repository;

import com.streaming.streaming_platform.model.Subscription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SubscriptionRepository extends JpaRepository<Subscription,Long> {
    List<Subscription>findBySubscriberId(Long subscriberId);
    List<Subscription>findByChannelId(Long channelId);
    Boolean existsBySubscriberIdAndChannelId(Long subscriberId, Long channelId);


}
