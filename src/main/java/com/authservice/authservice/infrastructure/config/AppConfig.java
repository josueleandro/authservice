package com.authservice.authservice.infrastructure.config;

import com.authservice.authservice.domain.port.in.*;
import com.authservice.authservice.domain.port.out.*;
import com.authservice.authservice.domain.service.*;
import com.authservice.authservice.infrastructure.adapter.out.persistence.r2dbc.SpringUserRepository;
import com.authservice.authservice.infrastructure.adapter.out.persistence.r2dbc.UserRepositoryAdapter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.reactive.TransactionalOperator;

@Configuration
public class AppConfig {

    @Bean UserRepositoryPort userRepositoryPort(SpringUserRepository repo) {
        return new UserRepositoryAdapter(repo);
    }

    @Bean RegisterUserUseCase registerUserUseCase(UserRepositoryPort users, TransactionalOperator transactionalOperator) {
        return new RegisterUserService(users, transactionalOperator);
    }
}

