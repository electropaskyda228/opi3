package com.electropaskyda.web5.UserTest;

import com.electropaskyda.web5.Users.User;
import com.electropaskyda.web5.Users.UserController;
import com.electropaskyda.web5.Users.UserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Locale;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class UserControllerTest {

    @Mock
    private UserService userService;

    @InjectMocks
    private UserController userController;

    @Test
    void login_ShouldCallUserService() {
        User testUser = new User();
        testUser.setUsername("test");
        testUser.setPassword("password");

        when(userService.findUser(any(User.class), any(Locale.class))).thenReturn(testUser);

        User result = userController.login(new Locale("ru", "RU"), testUser);

        assertEquals("test", result.getUsername());
        verify(userService).findUser(testUser, new Locale("ru", "RU"));
    }
}
