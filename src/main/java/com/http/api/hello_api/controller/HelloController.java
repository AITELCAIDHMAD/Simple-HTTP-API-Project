package com.http.api.hello_api.controller;

import com.http.api.hello_api.dto.ErrorResponse;
import com.http.api.hello_api.dto.HelloResponse;
import com.http.api.hello_api.dto.SuccessResponse;
import com.http.api.hello_api.service.HelloService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    private final HelloService helloService;

    public HelloController(HelloService helloService) {
        this.helloService = helloService;
    }

    @GetMapping("/hello-world")
    public ResponseEntity<HelloResponse> helloWorld(@RequestParam(required = false) String name) {
        try {
            String formattedName = helloService.validateAndFormatName(name);
            SuccessResponse response = new SuccessResponse("Hello " + formattedName);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            ErrorResponse errorResponse = new ErrorResponse("Invalid Input");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
        }
    }
}
