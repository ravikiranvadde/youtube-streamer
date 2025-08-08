package com.example.youtube_streamer.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.youtube_streamer.service.YouTubeService;
import com.fasterxml.jackson.databind.ObjectMapper;

@Controller
public class YouTubeController {

	private final YouTubeService youTubeService;
    private final ObjectMapper objectMapper;

    public YouTubeController(YouTubeService youTubeService) {
        this.youTubeService = youTubeService;
        this.objectMapper = new ObjectMapper();
    }

    @GetMapping("/api/search")
    @ResponseBody
    public ResponseEntity<String> search(
            @RequestParam String query,
            @RequestParam(required = false) String pageToken) {
        String result = youTubeService.searchVideos(query, pageToken).block();
        return ResponseEntity.ok(result);
    }
}
