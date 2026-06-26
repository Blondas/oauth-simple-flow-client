package com.chacaroja.oauthsimpleflow.client.dto;

public record ReviewDto(Long id, String content, int rating, BookDto book) {}