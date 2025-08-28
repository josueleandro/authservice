package com.authservice.authservice.infrastructure.adapter.in.web;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;


@Configuration
public class AuthRouter {
    @Bean
    RouterFunction<ServerResponse> authRoutes(AuthHandler handler) {
        return RouterFunctions.route().POST("/api/v1/usuarios", handler::registerUser).build();
    }

}
