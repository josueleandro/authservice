package com.authservice.authservice.domain.port.in;

import com.authservice.authservice.domain.model.User;
import reactor.core.publisher.Mono;

public interface RegisterUserUseCase {
    Mono<User> registerUser(String firstName, String lastName, String birthDate, String address, String phone,
                            String email, Double baseSalary);
}
