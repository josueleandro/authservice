package com.authservice.authservice.infrastructure.adapter.out.persistence.r2dbc;

import com.authservice.authservice.domain.model.User;
import com.authservice.authservice.domain.port.out.UserRepositoryPort;
import reactor.core.publisher.Mono;

public class UserRepositoryAdapter implements UserRepositoryPort {

    private final SpringUserRepository repository;

    public UserRepositoryAdapter(SpringUserRepository repository) {
        this.repository = repository;
    }

    private static User toDomain(UserEntity entity) {
        System.out.println("Iniciando construccion de respuesta: " + entity.toString());
        return new User(
                entity.id,
                entity.firstName,
                entity.lastName,
                entity.birthDate,
                entity.address,
                entity.phone,
                entity.email,
                entity.baseSalary,
                entity.createdAt
        );
    }

    private static UserEntity toEntity(User user) {
        System.out.println("Usuario recibido: "+ user.toString());
        UserEntity e = new UserEntity();
        e.id = user.getId();
        e.firstName = user.getFirstName();
        e.lastName = user.getLastName();
        e.birthDate = user.getBirthDate();
        e.address = user.getAddress();
        e.phone = user.getPhone();
        e.email = user.getEmail();
        e.baseSalary = user.getBaseSalary();
        e.createdAt = user.getCreatedAt();
        System.out.println("Transformando a Entity: " + e.toString());
        return e;
    }

    @Override
    public Mono<User> findByEmail(String email) {
        return repository.findByEmail(email).map(UserRepositoryAdapter::toDomain);
    }

    @Override
    public Mono<Boolean> existsByEmail(String email) {
        return repository.existsByEmail(email);
    }

    @Override
    public Mono<User> save(User user) {
        System.out.println("Usuario a crear: " + user.toString());
        return repository.save(toEntity(user))
                .doOnNext(userResponse -> System.out.println("Informacion:" + userResponse.toString()))
                .map(UserRepositoryAdapter::toDomain);
    }
}

