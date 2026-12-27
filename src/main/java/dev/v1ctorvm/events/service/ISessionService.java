package dev.v1ctorvm.events.service;

import dev.v1ctorvm.events.model.Session;

import java.util.List;

public interface ISessionService {

    public Session addSession(Session session);

    public List<Session> getAllSessions();

    public Session getSessionById(Long id);
}
