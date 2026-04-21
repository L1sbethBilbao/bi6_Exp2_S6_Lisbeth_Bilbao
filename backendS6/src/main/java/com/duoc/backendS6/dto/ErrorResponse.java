package com.duoc.backendS6.dto;

import java.util.List;

public record ErrorResponse(String message, List<String> details) {
}
