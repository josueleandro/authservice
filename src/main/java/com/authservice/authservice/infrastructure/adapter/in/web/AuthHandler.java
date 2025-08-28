package com.authservice.authservice.infrastructure.adapter.in.web;

import com.authservice.authservice.domain.port.in.RegisterUserUseCase;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;
import com.authservice.authservice.infrastructure.adapter.in.web.dto.RegisterUserRequest;

import java.util.HashMap;
import java.util.Map;

@Component
public class AuthHandler {
    private final RegisterUserUseCase registerUserUseCase;

    public AuthHandler(RegisterUserUseCase register) {
        this.registerUserUseCase = register;
    }
    public Mono<ServerResponse> registerUser(ServerRequest req) {
        return req.bodyToMono(RegisterUserRequest.class)
                .doOnNext(user -> System.out.println("Usuario recibido: " + user))
                .flatMap(r -> registerUserUseCase.registerUser(
                        r.firstName, r.lastName, r.birthDate, r.address, r.phone, r.email, r.baseSalary
                ))
                .flatMap(user -> {
                    Map<String, Object> response = new HashMap<>();
                    response.put("status", "success");
                    response.put("message", "Usuario creado correctamente");
                    response.put("userId", user.getId()); // Ejemplo de dato adicional

                    return ServerResponse
                            .status(HttpStatus.CREATED) // Código 201
                            .contentType(MediaType.APPLICATION_JSON)
                            .bodyValue(response);
                })
                .onErrorResume(IllegalArgumentException.class, e -> {
                    Map<String, Object> errorResponse = new HashMap<>();
                    errorResponse.put("status", "error");
                    errorResponse.put("message", e.getMessage());

                    return ServerResponse
                            .status(HttpStatus.CONFLICT)
                            .contentType(MediaType.APPLICATION_JSON)
                            .bodyValue(errorResponse);
                });
    }
}
