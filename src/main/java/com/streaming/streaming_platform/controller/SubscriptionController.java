package com.streaming.streaming_platform.controller;

import com.streaming.streaming_platform.model.Subscription;
import com.streaming.streaming_platform.service.SubscriptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/subscription")
public class SubscriptionController {

    private  SubscriptionService subscriptionService;

    public SubscriptionController(SubscriptionService subscriptionService){
        this.subscriptionService=subscriptionService;
    }
    @GetMapping
    public List<Subscription>getAllSubscriptions(){
        return subscriptionService.getAllSubscriptions();
    }
    @PostMapping
    public Subscription createSubscription(@RequestBody Subscription subscription){
        return subscriptionService.createSubscription(subscription);
    }

}
