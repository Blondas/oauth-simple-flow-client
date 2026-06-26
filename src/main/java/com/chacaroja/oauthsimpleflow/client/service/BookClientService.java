package com.chacaroja.oauthsimpleflow.client.service;

import com.chacaroja.oauthsimpleflow.client.dto.BookDto;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookClientService {

    private final RestClient bookRestClient;

    public List<BookDto> findAll() {
        return bookRestClient.get()
            .uri("/books")
            .retrieve()
            .body(new ParameterizedTypeReference<>() {});
    }

    public BookDto findById(Long id) {
        return bookRestClient.get()
            .uri("/books/{id}", id)
            .retrieve()
            .body(BookDto.class);
    }

    public BookDto create(BookDto book) {
        return bookRestClient.post()
            .uri("/books")
            .contentType(MediaType.APPLICATION_JSON)
            .body(book)
            .retrieve()
            .body(BookDto.class);
    }

    public BookDto update(Long id, BookDto book) {
        return bookRestClient.put()
            .uri("/books/{id}", id)
            .contentType(MediaType.APPLICATION_JSON)
            .body(book)
            .retrieve()
            .body(BookDto.class);
    }

    public void delete(Long id) {
        bookRestClient.delete()
            .uri("/books/{id}", id)
            .retrieve()
            .toBodilessEntity();
    }
}