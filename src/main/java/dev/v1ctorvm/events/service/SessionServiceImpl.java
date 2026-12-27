package dev.v1ctorvm.events.service;

import dev.v1ctorvm.events.exception.NotFoundException;
import dev.v1ctorvm.events.model.Session;
import dev.v1ctorvm.events.repository.SessionRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SessionServiceImpl implements ISessionService {

    private SessionRepo repo;

    public SessionServiceImpl(SessionRepo repo) {
        this.repo = repo;
    }

    @Override
    public Session addSession(Session session) {
        return repo.save(session);
    }

    @Override
    public List<Session> getAllSessions() {
        return repo.findAll();
    }

    @Override
    public Session getSessionById(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Session " + id + " not found"));
    }


}
