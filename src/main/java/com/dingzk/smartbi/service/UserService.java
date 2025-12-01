package com.dingzk.smartbi.service;

import com.dingzk.smartbi.model.entity.User;
import com.mybatisflex.core.service.IService;
import jakarta.servlet.http.HttpServletRequest;

/**
 *  服务层。
 *
 * @author dingzk
 */
public interface UserService extends IService<User> {
    long userRegister(String userAccount, String password, String checkedPassword);

    User userLogin(String userAccount, String password, HttpServletRequest request);

    /**
     * 获取当前登录用户
     * @param request request
     * @return 当前登录用户
     */
    User getLoginUser(HttpServletRequest request);

    /**
     * 用户登出
     * @param request request
     */
    void userLogout(HttpServletRequest request);
}
