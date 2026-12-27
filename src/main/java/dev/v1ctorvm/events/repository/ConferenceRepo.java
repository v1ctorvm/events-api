package dev.v1ctorvm.events.repository;

import dev.v1ctorvm.events.model.Conference;
import org.springframework.data.repository.ListCrudRepository;

public interface ConferenceRepo extends ListCrudRepository<Conference,Long> {
}
