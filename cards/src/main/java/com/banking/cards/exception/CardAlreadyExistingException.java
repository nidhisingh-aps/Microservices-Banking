package com.banking.cards.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class CardAlreadyExistingException extends RuntimeException{

    public CardAlreadyExistingException(String message) {
        super(message);
    }
}
