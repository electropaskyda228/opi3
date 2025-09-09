package com.electropaskyda.web5.Users;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class UserService {
    private final UserRepository userRepository;
    private static final Logger logger = LoggerFactory.getLogger(UserService.class);
    private final MessageSource messageSource;

    @Autowired
    public UserService(UserRepository userRepository, MessageSource messageSource) {
        this.userRepository = userRepository;
        this.messageSource = messageSource;
    }

    public User findUser(User user, Locale locale) {
        User result = userRepository.findByUsername(user.getUsername());
        if (result == null) {
            logger.info(messageSource.getMessage("user.create", null, locale) + " " + user.getUsername() + "\n");
            return createUser(user);
        }
        if (!user.comparePassword(result)) {
            logger.info(messageSource.getMessage("user.not_valid_password", null, locale) + "\n");
            return null;
        }
        logger.info(messageSource.getMessage("user.valid_password", null, locale) + "\n");
        return result;
    }

    public User createUser(User user) {
        user.prepareForSaving();
        return userRepository.save(user);
    }
}
