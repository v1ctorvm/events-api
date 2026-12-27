package dev.v1ctorvm.events.controller;

import dev.v1ctorvm.events.model.Session;
import dev.v1ctorvm.events.model.Subscription;
import dev.v1ctorvm.events.model.User;
import dev.v1ctorvm.events.service.ISubscriptionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class SubscriptionController {

    private ISubscriptionService service;

    public SubscriptionController(ISubscriptionService service) {
        this.service = service;
    }

    @PostMapping("/subscriptions")
    public ResponseEntity<Subscription> addSubscription(@RequestBody Subscription subscription) {
        return ResponseEntity.status(201).body(service.addSubscription(subscription));
    }

    @GetMapping("/subscriptions/user/{userId}")
    public ResponseEntity<List<Subscription>> getByUserId(@PathVariable Long userId) {
        User user =  new User();
        user.setUserId(userId);

        return ResponseEntity.ok(service.getAllByUser(user));
    }

    @GetMapping("/subscriptions/session/{id}")
    public ResponseEntity<List<Subscription>> getBySession(@PathVariable Long id) {
        Session session = new Session();
        session.setIdSession(id);

        return ResponseEntity.ok(service.getAllBySession(session));
    }
}
