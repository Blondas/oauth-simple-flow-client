package com.chacaroja.oauthsimpleflow.client.controller;

import com.chacaroja.oauthsimpleflow.client.dto.LibraryDto;
import com.chacaroja.oauthsimpleflow.client.service.LibraryClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/client/libraries")
@RequiredArgsConstructor
public class LibraryController {

    private final LibraryClientService libraryClient;

    @GetMapping
    public List<LibraryDto> all() {
        return libraryClient.findAll();
    }

    @GetMapping("/{id}")
    public LibraryDto one(@PathVariable Long id) {
        return libraryClient.findById(id);
    }

    @PostMapping
    public LibraryDto create(@RequestBody LibraryDto library) {
        return libraryClient.create(library);
    }

    @PutMapping("/{id}")
    public LibraryDto update(@PathVariable Long id, @RequestBody LibraryDto library) {
        return libraryClient.update(id, library);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        libraryClient.delete(id);
    }
}
