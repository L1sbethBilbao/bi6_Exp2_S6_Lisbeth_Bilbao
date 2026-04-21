package com.duoc.backendS6.dto;

import java.util.List;

public record LoginResponse(String token, String tokenType, long expiresInSeconds, List<String> roles) {
}
