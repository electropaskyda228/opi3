package com.electropaskyda.web5.UserTest;

import com.electropaskyda.web5.Users.User;
import com.electropaskyda.web5.Users.UserRepository;
import com.electropaskyda.web5.Users.UserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.MessageSource;

import java.util.Locale;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private MessageSource messageSource;

    @InjectMocks
    private UserService userService;

    @Test
    void findUser_ShouldReturnNullIfNotExists() {
        when(userRepository.findByUsername("nonExistingUser")).thenReturn(null);

        when(messageSource.getMessage(eq("user.create"), isNull(), any(Locale.class)))
                .thenReturn("User created: ");

        User userToFind = new User();
        userToFind.setUsername("nonExistingUser");

        User result = userService.findUser(userToFind, new Locale("ru", "RU"));

        assertNull(result);
    }
}
