package com.example.youtube_streamer.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import reactor.core.publisher.Mono;

@Service
public class YouTubeService {

	@Value("${youtube.api-key}")
	private String apiKey;

	private final WebClient webClient = WebClient.create("https://www.googleapis.com/youtube/v3");

	public Mono<String> searchVideos(String query, String pageToken) {
		return webClient.get()
	            .uri(uriBuilder -> {
	                uriBuilder.path("/search")
	                        .queryParam("part", "snippet")
	                        .queryParam("q", query)
	                        .queryParam("type", "video")
	                        .queryParam("maxResults", 10)  // Increase results per page
	                        .queryParam("key", apiKey);
	                if (pageToken != null && !pageToken.isEmpty()) {
	                    uriBuilder.queryParam("pageToken", pageToken);
	                }
	                return uriBuilder.build();
	            })
	            .retrieve()
	            .bodyToMono(String.class);
	}
}