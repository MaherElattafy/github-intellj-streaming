package com.streaming.streaming_platform.service;

import com.streaming.streaming_platform.model.UserActivity;
import com.streaming.streaming_platform.repository.UserActivityRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class UserActivityService {
    private UserActivityRepository userActivityRepository;
    public List<UserActivity> getAllActivity() {

        return userActivityRepository.findAll();
    }

    public UserActivity logActivity(UserActivity activity){
        return userActivityRepository.save(activity);
    }
}
