package com.game;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class FortuneNotFoundException extends RuntimeException {

    public FortuneNotFoundException(int id) {
        super("Fortune not found: " + id);
    }
}
