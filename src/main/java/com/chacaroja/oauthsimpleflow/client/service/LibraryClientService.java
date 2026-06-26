package com.chacaroja.oauthsimpleflow.client.service;

import com.chacaroja.oauthsimpleflow.client.dto.LibraryDto;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LibraryClientService {

    private final RestClient libraryRestClient;

    public List<LibraryDto> findAll() {
        return libraryRestClient.get()
            .uri("/libraries")
            .retrieve()
            .body(new ParameterizedTypeReference<>() {});
    }

    public LibraryDto findById(Long id) {
        return libraryRestClient.get()
            .uri("/libraries/{id}", id)
            .retrieve()
            .body(LibraryDto.class);
    }

    public LibraryDto create(LibraryDto library) {
        return libraryRestClient.post()
            .uri("/libraries")
            .contentType(MediaType.APPLICATION_JSON)
            .body(library)
            .retrieve()
            .body(LibraryDto.class);
    }

    public LibraryDto update(Long id, LibraryDto library) {
        return libraryRestClient.put()
            .uri("/libraries/{id}", id)
            .contentType(MediaType.APPLICATION_JSON)
            .body(library)
            .retrieve()
            .body(LibraryDto.class);
    }

    public void delete(Long id) {
        libraryRestClient.delete()
            .uri("/libraries/{id}", id)
            .retrieve()
            .toBodilessEntity();
    }
}