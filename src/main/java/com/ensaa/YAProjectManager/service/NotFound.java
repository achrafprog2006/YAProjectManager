package com.ensaa.YAProjectManager.service;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

class NotFound extends ResponseStatusException {

    NotFound(String ressource, Long id) {
        super(HttpStatus.NOT_FOUND, ressource + " introuvable : " + id);
    }
}
