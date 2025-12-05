package com.streaming.streaming_platform.controller;

import com.streaming.streaming_platform.model.Video;
import com.streaming.streaming_platform.service.VideoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/videos")
public class VideoController {
    private VideoService videoService;

    public VideoController(VideoService videoService){

        this.videoService=videoService;
    }
    @GetMapping
    public List<Video> getAllVideos(){
        return videoService.getAllVideos();

    }
    @PostMapping
    public Video createVideo(@RequestBody Video video){
        return videoService.createVideo(video);

    }
}
