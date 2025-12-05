package com.streaming.streaming_platform.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name="subscriptions")
public class Subscription {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "sub_id")
    private long subId;

    @ManyToOne
    @JoinColumn(name="subscriber_id")
    private User subscriber;

    @ManyToOne
    @JoinColumn(name="channel_id")
    private User channel;

    private LocalDateTime subscriptionDate;

    public Subscription(){

    }

    public Subscription(User subscriber,User channel){
        this.subscriber=subscriber;
        this.channel=channel;
        this.subscriptionDate=LocalDateTime.now();

    }

    public long getId() {
        return subId;
    }

    public void setId(long subId) {
        this.subId = subId;
    }

    public User getSubscriber() {
        return subscriber;
    }

    public void setSubscriber(User subscriber) {
        this.subscriber = subscriber;
    }

    public User getChannel() {
        return channel;
    }

    public void setChannel(User channel) {
        this.channel = channel;
    }

    public LocalDateTime getSubscriptionDate() {

        return subscriptionDate;
    }

    public void setSubscriptionDate(LocalDateTime subscriptionDate) {
        this.subscriptionDate = subscriptionDate;
    }
}
