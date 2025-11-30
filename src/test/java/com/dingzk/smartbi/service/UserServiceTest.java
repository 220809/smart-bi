package com.dingzk.smartbi.service;

import com.dingzk.smartbi.model.entity.User;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UserServiceTest {

    @Resource
    private UserService userService;
    @Test
    public void testAddUser() {
        User user = User.builder()
                .userAccount("test1")
                .password("test123")
                .build();
        boolean result = userService.save(user);
        Assertions.assertTrue(result);
    }
}