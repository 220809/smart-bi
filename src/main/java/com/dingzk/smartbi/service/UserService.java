package com.dingzk.smartbi.service;

import com.mybatisflex.core.service.IService;
import com.dingzk.smartbi.model.entity.User;
import jakarta.servlet.http.HttpServletRequest;

/**
 *  服务层。
 *
 * @author dingzk
 */
public interface UserService extends IService<User> {
    long userRegister(String userAccount, String password, String checkedPassword);

    User userLogin(String userAccount, String password, HttpServletRequest request);
}
