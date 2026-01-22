package com.streaming.streaming_platform.service;

import com.streaming.streaming_platform.model.Video;
import com.streaming.streaming_platform.repository.VideoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class VideoService {
    private VideoRepository videoRepository;
    public VideoService(VideoRepository videoRepository){
        this.videoRepository=videoRepository;
    }
    public  List<Video> getAllVideos() {
        return videoRepository.findAll();
    }

    public Video createVideo(Video video) {
        return null;
    }
}
