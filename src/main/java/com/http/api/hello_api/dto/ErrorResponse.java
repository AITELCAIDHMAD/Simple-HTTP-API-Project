package com.http.api.hello_api.dto;

public record ErrorResponse(String error) implements HelloResponse {
}
