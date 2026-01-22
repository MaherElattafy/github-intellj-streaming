package com.streaming.streaming_platform.repository;

import com.streaming.streaming_platform.model.UserActivity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface UserActivityRepository extends JpaRepository<UserActivity,Long> {
    List<UserActivity>findByUserId(Long userId);
//    List<UserActivity>findByVideoId(Long videoId);
    List<UserActivity>findByAction(String action);
}
