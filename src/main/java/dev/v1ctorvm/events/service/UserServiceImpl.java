package dev.v1ctorvm.events.service;

import dev.v1ctorvm.events.exception.NotFoundException;
import dev.v1ctorvm.events.model.User;
import dev.v1ctorvm.events.repository.UserRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements IUserService{

    private UserRepo repo;

    public UserServiceImpl(UserRepo repo) {
        this.repo = repo;
    }

    @Override
    public User addUser(User user) {
        return repo.save(user);
    }

    @Override
    public User getUserById(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("User " + id + " not found"));
    }

    @Override
    public User getUserByEmail(String email) {
        return repo.findByEmail(email).orElseThrow(() -> new NotFoundException("Email " + email + " not registered"));
    }

    @Override
    public List<User> getAllUsers() {
        return repo.findAll();
    }
}
