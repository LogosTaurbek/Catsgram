package ru.yandex.practicum.catsgram.service;

import ru.yandex.practicum.catsgram.model.User;

import java.util.Map;
import java.util.HashMap;

public class UserService {
    private final Map<Long, User> users = new HashMap<>();
}
