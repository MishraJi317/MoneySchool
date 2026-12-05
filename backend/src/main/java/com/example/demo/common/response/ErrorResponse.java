package com.example.demo.common.response;


import java.time.Instant;
public record ErrorResponse(Instant timestamp, int status, String message) {}
