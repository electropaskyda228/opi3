package com.electropaskyda.web5.UserTest;

import com.electropaskyda.web5.Users.User;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.security.NoSuchAlgorithmException;

class UserTest {

    // Тест 1: Проверка генерации случайной соли
    @Test
    void generateRandomString_ShouldReturnStringOfCorrectLength() {
        int length = 8;
        String randomString = User.generateRandomString(length);
        assertEquals(length, randomString.length());
    }

    // Тест 2: Проверка, что соль генерируется при создании пользователя
    @Test
    void userConstructor_ShouldGenerateSault() {
        User user = new User();
        assertNotNull(user.getSault());
        assertFalse(user.getSault().isEmpty());
    }

    // Тест 3: Проверка хеширования пароля с перцем и солью
    @Test
    void prepareForSaving_ShouldHashPassword() throws NoSuchAlgorithmException {
        User user = new User();
        user.setPassword("testPassword");
        user.prepareForSaving();

        assertNotNull(user.getPassword());
        assertNotEquals("testPassword", user.getPassword());
        assertEquals(64, user.getPassword().length()); // SHA-256 produces 64-character hex string
    }

    // Тест 4: Проверка сравнения паролей (успешный случай)
    @Test
    void comparePassword_ShouldReturnTrueForMatchingPasswords() {
        User user1 = new User();
        user1.setPassword("kiroman");

        User user2 = new User();
        user2.setPassword("kiroman");
        user2.setSault(user1.getSault()); // Используем ту же соль
        user2.prepareForSaving();

        assertTrue(user1.comparePassword(user2));
    }

    // Тест 5: Проверка сравнения паролей (неудачный случай)
    @Test
    void comparePassword_ShouldReturnFalseForDifferentPasswords() {
        User user1 = new User();
        user1.setPassword("testPassword1");
        user1.prepareForSaving();

        User user2 = new User();
        user2.setPassword("testPassword2");
        user2.setSault(user1.getSault());
        user2.prepareForSaving();

        assertFalse(user1.comparePassword(user2));
    }

    // Тест 6: Проверка, что хеши разные для одинаковых паролей с разной солью
    @Test
    void prepareForSaving_ShouldProduceDifferentHashesForSamePasswordWithDifferentSaults() {
        User user1 = new User();
        user1.setPassword("testPassword");
        user1.prepareForSaving();

        User user2 = new User();
        user2.setPassword("testPassword");
        user2.prepareForSaving(); // Генерирует новую соль

        assertNotEquals(user1.getPassword(), user2.getPassword());
    }

    // Тест 7: Проверка обработки исключения в getHash
    @Test
    void getHash_ShouldHandleException() {
        User user = new User();
        user.setPassword(null);
        assertDoesNotThrow(() -> user.prepareForSaving());
    }

    // Тест 8: Проверка установки и получения username
    @Test
    void usernameSetterAndGetter_ShouldWorkCorrectly() {
        User user = new User();
        user.setUsername("testUser");
        assertEquals("testUser", user.getUsername());
    }

    // Тест 9: Проверка установки и получения ID
    @Test
    void idSetterAndGetter_ShouldWorkCorrectly() {
        User user = new User();
        user.setId(123L);
        assertEquals(123L, user.getId());
    }

    // Тест 10: Проверка, что pepper является константой
    @Test
    void pepper_ShouldBeConstant() {
        User user1 = new User();
        User user2 = new User();

        // Хешируем один и тот же пароль с одной солью
        user1.setPassword("test");
        user1.setSault("sault123");
        user1.prepareForSaving();

        user2.setPassword("test");
        user2.setSault("sault123");
        user2.prepareForSaving();

        assertEquals(user1.getPassword(), user2.getPassword());
    }
}
