package com.streaming.streaming_platform.service;

import com.streaming.streaming_platform.model.Subscription;
import com.streaming.streaming_platform.repository.SubscriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class SubscriptionService {
    private SubscriptionRepository subscriptionRepository;
    public List<Subscription> getAllSubscriptions() {
        return subscriptionRepository.findAll();
    }

    public Subscription createSubscription(Subscription subscription) {
        return subscriptionRepository.save(subscription);
    }
}
