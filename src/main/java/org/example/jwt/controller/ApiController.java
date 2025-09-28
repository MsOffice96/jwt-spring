package org.example.jwt.controller;

import lombok.Getter;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/api")
public class ApiController {
    @GetMapping
    public ResponseEntity<Object> apiGet(){
        return ResponseEntity.ok("/v1/api -> ok");
    }
}
