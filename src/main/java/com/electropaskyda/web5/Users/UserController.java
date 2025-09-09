package com.electropaskyda.web5.Users;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Locale;

@RestController
public class UserController {
    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/login")
    public User login(@RequestHeader(value = "Accept-Language", required = false) Locale locale, @RequestBody User user) {
        return userService.findUser(user, locale);
    }

    @GetMapping("/health")
    public String health() {
        return "kiroman is the best king";
    }
}
