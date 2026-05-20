package com.example.java_web_service_20_5_2026.model.dto.reponse;

import org.springframework.http.HttpStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class ApiDataRepo<T> {
    private boolean success;
    private String message;
    private T data;
    private HttpStatus httpStatus;
}
