package dev.v1ctorvm.events.service;

import dev.v1ctorvm.events.model.User;

import java.util.List;

public interface IUserService {
    public User addUser(User user);
    public User getUserById(Long id);
    public User getUserByEmail(String email);
    public List<User> getAllUsers();
}
