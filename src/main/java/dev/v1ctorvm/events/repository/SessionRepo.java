package dev.v1ctorvm.events.repository;

import dev.v1ctorvm.events.model.Session;
import org.springframework.data.repository.ListCrudRepository;

public interface SessionRepo extends ListCrudRepository<Session,Long> {
}
