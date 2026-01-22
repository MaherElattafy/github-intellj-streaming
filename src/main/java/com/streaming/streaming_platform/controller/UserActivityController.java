package com.streaming.streaming_platform.controller;

import com.streaming.streaming_platform.model.UserActivity;
import com.streaming.streaming_platform.service.UserActivityService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user_activity")
public class UserActivityController {
    private final UserActivityService activityService;
    private UserActivityService userActivityService;

    public UserActivityController(UserActivityService activityService){
        this.activityService=activityService;
    }
    @GetMapping
    public List<UserActivity>getAllActivity(){
        return activityService.getAllActivity();
    }
    @PostMapping
    public UserActivity logActivity(@RequestBody UserActivity activity ){
        return activityService.logActivity(activity);
    }
}
