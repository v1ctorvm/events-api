package dev.v1ctorvm.events.service;

import dev.v1ctorvm.events.exception.NotFoundException;
import dev.v1ctorvm.events.model.Conference;
import dev.v1ctorvm.events.repository.ConferenceRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConferenceServiceImpl implements IConferenceService{

    private ConferenceRepo repo;

    public ConferenceServiceImpl(ConferenceRepo repo) {
        this.repo = repo;
    }

    @Override
    public Conference addConference(Conference conference) {
        return repo.save(conference);
    }

    @Override
    public Conference getConferenceById(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Conference " + id + " not found"));
    }

    @Override
    public List<Conference> getAllConferences() {
        return repo.findAll();
    }
}
