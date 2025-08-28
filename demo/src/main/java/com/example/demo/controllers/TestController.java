package com.example.demo.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class TestController {

    @GetMapping("/hello")
    public ResponseEntity<Object> sayHello() {
        return ResponseEntity
        .status(HttpStatus.NOT_FOUND)
        .body(new NotFoundMessage());
    }

    private  class NotFoundMessage {
        public String message = "Is not not ok loser";
    }
}
