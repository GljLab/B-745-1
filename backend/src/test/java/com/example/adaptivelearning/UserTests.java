package com.example.adaptivelearning;

import com.example.adaptivelearning.entity.User;
import com.example.adaptivelearning.service.UserService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@Transactional
class UserTests {

    @Autowired
    private UserService userService;

    @Test
    void testRegisterAndLogin() {
        User user = new User();
        user.setUsername("testuser");
        user.setPassword("password");
        user.setEmail("test@example.com");
        user.setRole(User.Role.USER);
        user.setNickname("TestUser");

        // Test Register
        User registered = userService.register(user);
        Assertions.assertNotNull(registered.getId());
        Assertions.assertEquals("testuser", registered.getUsername());

        // Test Login
        User loggedIn = userService.login("testuser", "password");
        Assertions.assertNotNull(loggedIn);
        Assertions.assertEquals(registered.getId(), loggedIn.getId());

        // Test Bad Login
        User badLogin = userService.login("testuser", "wrong");
        Assertions.assertNull(badLogin);
    }
}
