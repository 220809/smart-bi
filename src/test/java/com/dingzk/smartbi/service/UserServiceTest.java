package com.dingzk.smartbi.service;

import com.dingzk.smartbi.exception.BusinessException;
import com.dingzk.smartbi.model.entity.User;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UserServiceTest {

    @Resource
    private UserService userService;

    private static final String TEST_USER_ACCOUNT = "test1";
    private static final String TEST_PASSWORD = "12345678";
    @Test
    public void testAddUser() {
        User user = User.builder()
                .userAccount("test1")
                .password("test123")
                .build();
        boolean result = userService.save(user);
        Assertions.assertTrue(result);
    }

    @Test
    void test_userRegisterFailed_whenParamsAnyBlank() {
        final String errorMessage = "账号、密码、确认密码不能为空";

        BusinessException exception1 = Assertions.assertThrows(BusinessException.class, () ->
                userService.userRegister("", "", ""));
        Assertions.assertEquals(errorMessage, exception1.getMessage());

        BusinessException exception2 = Assertions.assertThrows(BusinessException.class, () ->
                userService.userRegister(TEST_USER_ACCOUNT, "", ""));
        Assertions.assertEquals(errorMessage, exception2.getMessage());

        BusinessException exception3 = Assertions.assertThrows(BusinessException.class, () ->
                userService.userRegister("", TEST_PASSWORD, ""));
        Assertions.assertEquals(errorMessage, exception3.getMessage());

        BusinessException exception4 = Assertions.assertThrows(BusinessException.class, () ->
                userService.userRegister("", "", TEST_PASSWORD));
        Assertions.assertEquals(errorMessage, exception4.getMessage());

        BusinessException exception5 = Assertions.assertThrows(BusinessException.class, () ->
                userService.userRegister("", TEST_PASSWORD, TEST_PASSWORD));
        Assertions.assertEquals(errorMessage, exception5.getMessage());

        BusinessException exception6 = Assertions.assertThrows(BusinessException.class, () ->
                userService.userRegister(TEST_USER_ACCOUNT, "", TEST_PASSWORD));
        Assertions.assertEquals(errorMessage, exception6.getMessage());

        BusinessException exception7 = Assertions.assertThrows(BusinessException.class, () ->
                userService.userRegister(TEST_USER_ACCOUNT, TEST_PASSWORD, ""));
        Assertions.assertEquals(errorMessage, exception7.getMessage());

    }

    @Test
    void test_userRegisterFailed_whenAccountLengthIsInvalid() {
        BusinessException exception = Assertions.assertThrows(BusinessException.class, () ->
                userService.userRegister("123", TEST_PASSWORD, TEST_PASSWORD));
        Assertions.assertEquals("账号长度不合法", exception.getMessage());
    }

    @Test
    void test_userRegisterFailed_whenPasswordLengthIsInvalid() {
        BusinessException exception = Assertions.assertThrows(BusinessException.class, () ->
                userService.userRegister(TEST_USER_ACCOUNT, "123", "123"));
        Assertions.assertEquals("密码长度不合法", exception.getMessage());
    }

    @Test
    void test_userRegisterFailed_whenPasswordAndCheckedPasswordNotMatch() {
        BusinessException exception = Assertions.assertThrows(BusinessException.class, () ->
                userService.userRegister(TEST_USER_ACCOUNT, TEST_PASSWORD, "123"));
        Assertions.assertEquals("密码和确认密码不一致", exception.getMessage());
    }

    @Test
    void test_userRegisterFailed_whenAccountAlreadyExist() {
        BusinessException exception = Assertions.assertThrows(BusinessException.class, () ->
                userService.userRegister(TEST_USER_ACCOUNT, TEST_PASSWORD, TEST_PASSWORD));
        Assertions.assertEquals("账号已被注册", exception.getMessage());
    }

    @Test
    void test_userRegisterSuccess() {
        // 测试前若数据库存在该用户，请提前删除
        long userId = userService.userRegister("test2", TEST_PASSWORD, TEST_PASSWORD);
        Assertions.assertTrue(userId > 0);
    }

    @Test
    void test_userLoginFailed_whenParamsAnyBlank() {
        final String errorMessage = "账号或密码不能为空";

        BusinessException exception1 = Assertions.assertThrows(BusinessException.class, () ->
                userService.userLogin("", "", null));
        Assertions.assertEquals(errorMessage, exception1.getMessage());

        BusinessException exception2 = Assertions.assertThrows(BusinessException.class, () ->
                userService.userLogin(TEST_USER_ACCOUNT, "", null));
        Assertions.assertEquals(errorMessage, exception2.getMessage());

        BusinessException exception3 = Assertions.assertThrows(BusinessException.class, () ->
                userService.userLogin("", TEST_PASSWORD, null));
        Assertions.assertEquals(errorMessage, exception3.getMessage());
    }

    @Test
    void test_userLoginFailed_whenUserAccountIllegal() {
        BusinessException exception = Assertions.assertThrows(BusinessException.class, () ->
                userService.userLogin("123", TEST_PASSWORD, null));
        Assertions.assertEquals("账号长度不合法", exception.getMessage());
    }

    @Test
    void test_userLoginFailed_whenPasswordIllegal() {
        BusinessException exception = Assertions.assertThrows(BusinessException.class, () ->
                userService.userLogin(TEST_USER_ACCOUNT, "123", null));
        Assertions.assertEquals("密码长度不合法", exception.getMessage());
    }

    @Test
    void test_userLoginFailed_whenPasswordWrong() {
        BusinessException exception = Assertions.assertThrows(BusinessException.class, () ->
                userService.userLogin(TEST_USER_ACCOUNT, TEST_PASSWORD, null));
        Assertions.assertEquals("账号或密码错误", exception.getMessage());
    }

    @Test
    void test_userLoginSuccess() {
        User user = userService.userLogin("test3", TEST_PASSWORD, null);
        Assertions.assertNotNull(user);
    }
}