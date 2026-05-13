package com.proyect_netflix.DTO;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
public class ErrorResponseDTO {
    private int status;
    private String message;
    private LocalDateTime timestamp;
}