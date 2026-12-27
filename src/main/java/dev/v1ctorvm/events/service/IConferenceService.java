package dev.v1ctorvm.events.service;

import dev.v1ctorvm.events.model.Conference;

import java.util.List;

public interface IConferenceService {
    public Conference addConference(Conference conference);
    public Conference getConferenceById(Long id);
    public List<Conference> getAllConferences();
}
