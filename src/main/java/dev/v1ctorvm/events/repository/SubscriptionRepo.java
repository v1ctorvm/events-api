package dev.v1ctorvm.events.repository;

import dev.v1ctorvm.events.model.Session;
import dev.v1ctorvm.events.model.Subscription;
import dev.v1ctorvm.events.model.SubscriptionID;
import dev.v1ctorvm.events.model.User;
import org.springframework.data.repository.ListCrudRepository;

import java.util.List;

public interface SubscriptionRepo extends ListCrudRepository<Subscription, SubscriptionID> {

    public List<Subscription> findByIdUser(User user);
    public List<Subscription> findByIdSession(Session session);
}
