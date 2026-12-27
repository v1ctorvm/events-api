package dev.v1ctorvm.events.repository;

import dev.v1ctorvm.events.model.User;
import org.springframework.data.repository.ListCrudRepository;

import java.util.Optional;

public interface UserRepo extends ListCrudRepository<User,Long> {

    public Optional<User> findByEmail(String email);
}
