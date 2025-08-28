package com.authservice.authservice.domain.service;

import com.authservice.authservice.domain.model.User;
import com.authservice.authservice.domain.port.in.RegisterUserUseCase;
import com.authservice.authservice.domain.port.out.UserRepositoryPort;
import com.authservice.authservice.web.exception.EmailAlreadyExistsException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.transaction.reactive.TransactionalOperator;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import java.time.Instant;
import java.util.UUID;

public class RegisterUserService implements RegisterUserUseCase {

    private static final Logger log = LoggerFactory.getLogger(RegisterUserService.class);
    private final UserRepositoryPort userRepository;
    private final TransactionalOperator transactionalOperator;

    public RegisterUserService(UserRepositoryPort userRepository, TransactionalOperator transactionalOperator) {
        this.userRepository = userRepository;
        this.transactionalOperator = transactionalOperator;
    }

    @Override
    public Mono<User> registerUser(String firstName, String lastName, String birthdate,
                                   String address, String phone, String email,
                                   Double baseSalary) {
        log.info("Creando usuario: " + firstName);
        return  userRepository.existsByEmail(email)
                .doOnNext(exist -> System.out.println("Respuesta validando email:" + exist))
                .flatMap(exists -> {
                    if(exists) {
                        return Mono.error(new EmailAlreadyExistsException("Email ya registrado"));
                    }
                    return userRepository.save(
                            new User(
                                    UUID.randomUUID().toString(),
                                    firstName,
                                    lastName,
                                    birthdate,
                                    address,
                                    phone,
                                    email,
                                    baseSalary,
                                    Instant.now()
                            ));
                })
                .doOnNext(saved -> System.out.println("Usuario guardado: " + saved))
                .as(transactionalOperator::transactional);
    }
}
