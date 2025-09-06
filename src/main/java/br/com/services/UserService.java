package br.com.services;

import br.com.exceptions.UserNotFoundException;
import br.com.modal.User;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.UUID;

@ApplicationScoped
public class UserService {

    public User createUser(User user) {
        User.persist(user);
        return user;
    }

    public List<User> findAllUsers(Integer page, Integer pageSize) {
        return User.findAll()
                .page(page, pageSize)
                .list();
    }

    public User findUserById(UUID userId) {
        return (User) User.findByIdOptional(userId)
                .orElseThrow(UserNotFoundException::new);
    }

    public User updateUser(UUID userId, User users) {
        var user = findUserById(userId);

        user.username = users.username;
        user.email = users.email;

        User.persist(user);

        return user;
    }

    public void deleteUser(UUID userId) {
        var user = findUserById(userId);

        User.deleteById(user.id);
    }
}
