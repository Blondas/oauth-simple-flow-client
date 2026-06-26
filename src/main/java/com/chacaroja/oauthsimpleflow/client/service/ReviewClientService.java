package com.chacaroja.oauthsimpleflow.client.service;

import com.chacaroja.oauthsimpleflow.client.dto.ReviewDto;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewClientService {

    private final RestClient reviewRestClient;

    public List<ReviewDto> findAll() {
        return reviewRestClient.get()
            .uri("/reviews")
            .retrieve()
            .body(new ParameterizedTypeReference<>() {});
    }

    public ReviewDto findById(Long id) {
        return reviewRestClient.get()
            .uri("/reviews/{id}", id)
            .retrieve()
            .body(ReviewDto.class);
    }

    public ReviewDto create(ReviewDto review) {
        return reviewRestClient.post()
            .uri("/reviews")
            .contentType(MediaType.APPLICATION_JSON)
            .body(review)
            .retrieve()
            .body(ReviewDto.class);
    }

    public ReviewDto update(Long id, ReviewDto review) {
        return reviewRestClient.put()
            .uri("/reviews/{id}", id)
            .contentType(MediaType.APPLICATION_JSON)
            .body(review)
            .retrieve()
            .body(ReviewDto.class);
    }

    public void delete(Long id) {
        reviewRestClient.delete()
            .uri("/reviews/{id}", id)
            .retrieve()
            .toBodilessEntity();
    }
}