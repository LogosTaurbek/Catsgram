package ru.yandex.practicum.catsgram.service;

import org.springframework.stereotype.Service;
import ru.yandex.practicum.catsgram.exception.ConditionsNotMetException;
import ru.yandex.practicum.catsgram.exception.DuplicatedDataException;
import ru.yandex.practicum.catsgram.exception.NotFoundException;
import ru.yandex.practicum.catsgram.model.User;

import java.time.Instant;
import java.util.Collection;
import java.util.Map;
import java.util.HashMap;
import java.util.Optional;

@Service
public class UserService {
    private final Map<Long, User> users = new HashMap<>();

    public Collection<User> getUsers() {
        return users.values();
    }

    public User addUser(User newUser) {
        String email = newUser.getEmail();
        if(email == null || email == ""){
            throw new ConditionsNotMetException("Имейл должен быть указан");
        }
        for (User user : users.values()) {
            if (user.getEmail().equals(email)) {
                throw new DuplicatedDataException("Этот имейл уже используется");
            }
        }
        newUser.setId(getNextId());
        newUser.setRegistrationDate(Instant.now());
        users.put(newUser.getId(), newUser);
        return newUser;
    }

    public User updateUser(User updatedUser) {
        if (updatedUser.getId() == null) {
            throw new ConditionsNotMetException("Id должен быть указан");
        }
        for (User user : users.values()) {
            if (user.getEmail().equals(updatedUser.getEmail())) {
                throw new DuplicatedDataException("Этот имейл уже используется");
            }
        }
        long id = updatedUser.getId();
        if (users.containsKey(id)) {
            User oldUser = users.get(id);
            if (updatedUser.getEmail() == null) {
                updatedUser.setEmail(oldUser.getEmail());
            }
            if (updatedUser.getUsername() == null) {
                updatedUser.setUsername(oldUser.getUsername());
            }
            if (updatedUser.getPassword() == null) {
                updatedUser.setPassword(oldUser.getPassword());
            }
            users.put(id, updatedUser);
            return updatedUser;
        }
        throw new NotFoundException("Пользователь с id = " + updatedUser.getId() + " не найден");
    }

    public Optional<User> findUserById(Long id) {
        if (users.containsKey(id)) {
            return Optional.of(users.get(id));
        }
        return Optional.empty();
    }

    public User getUserById(long id) {
        if (!users.containsKey(id)) {
            throw new NotFoundException("Пользователь с id = " + id + " не найден");
        }
        return users.get(id);
    }

    private long getNextId() {
        long currentMaxId = users.keySet()
                .stream()
                .mapToLong(id -> id)
                .max()
                .orElse(0);
        return ++currentMaxId;
    }
}
