package ru.yandex.practicum.catsgram.controller;

import org.springframework.web.bind.annotation.GetMapping;
import ru.yandex.practicum.catsgram.model.User;

import java.util.Collection;

public class UserController {



    @GetMapping
    public String getUser() {
        return "<h1>Приветствуем вас в приложении Котограм<h1>";
    }
}
