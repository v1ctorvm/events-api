package dev.v1ctorvm.events.service;

import dev.v1ctorvm.events.model.Session;
import dev.v1ctorvm.events.model.Subscription;
import dev.v1ctorvm.events.model.User;

import java.util.List;

public interface ISubscriptionService {

    public Subscription addSubscription(Subscription subscription);

    public List<Subscription> getAllByUser(User user);

    public List<Subscription> getAllBySession(Session session);

}
