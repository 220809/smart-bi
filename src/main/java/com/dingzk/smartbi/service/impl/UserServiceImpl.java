package com.dingzk.smartbi.service.impl;

import cn.hutool.core.util.StrUtil;
import com.dingzk.smartbi.common.ErrorCode;
import com.dingzk.smartbi.constant.UserConstant;
import com.dingzk.smartbi.exception.BusinessException;
import com.dingzk.smartbi.mapper.UserMapper;
import com.dingzk.smartbi.model.entity.User;
import com.dingzk.smartbi.service.UserService;
import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

/**
 *  服务层实现。
 *
 * @author dingzk
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User>  implements UserService {

    @Override
    public long userRegister(String userAccount, String password, String checkedPassword) {
        // 1. 参数校验
        // 账号、密码、确认密码全不能为空
        if (StrUtil.hasBlank(userAccount, password, checkedPassword)) {
            throw new BusinessException(ErrorCode.BAD_PARAM_ERROR, "账号、密码、确认密码不能为空");
        }
        // 用户名长度不小于4位，不大于11位
        if (userAccount.length() < 4 || userAccount.length() > 11) {
            throw new BusinessException(ErrorCode.BAD_PARAM_ERROR, "账号长度不合法");
        }
        // 密码长度不小于8位，不大于16位
        if (password.length() < 8 || password.length() > 16) {
            throw new BusinessException(ErrorCode.BAD_PARAM_ERROR, "密码长度不合法");
        }
        // 密码和确认密码要一致
        if (!password.equals(checkedPassword)) {
            throw new BusinessException(ErrorCode.BAD_PARAM_ERROR, "密码和确认密码不一致");
        }

        // 2. 账号是否已存在
        synchronized (userAccount.intern()) {
            QueryWrapper queryWrapper = new QueryWrapper();
            queryWrapper.eq("user_account", userAccount);
            if (this.count(queryWrapper) > 0) {
                throw new BusinessException(ErrorCode.BAD_PARAM_ERROR, "账号已被注册");
            }
        }

        // 3. 密码加密
        String encryptPassword = encryptPassword(password);

        // 4. 注册用户
        User user = User.builder()
                .userAccount(userAccount)
                .username(userAccount)
                .password(encryptPassword).build();
        this.save(user);
        return user.getId();
    }

    @Override
    public User userLogin(String userAccount, String password, HttpServletRequest request) {
        // 1. 参数校验
        // 账号或密码不能为空
        if (StrUtil.hasBlank(userAccount, password)) {
            throw new BusinessException(ErrorCode.BAD_PARAM_ERROR, "账号或密码不能为空");
        }
        // 账号长度合法
        if (userAccount.length() < 4 || userAccount.length() > 11) {
            throw new BusinessException(ErrorCode.BAD_PARAM_ERROR, "账号长度不合法");
        }
        // 密码长度合法
        if (password.length() < 8 || password.length() > 16) {
            throw new BusinessException(ErrorCode.BAD_PARAM_ERROR, "密码长度不合法");
        }

        // 2. 查询数据库尝试登录
        QueryWrapper queryWrapper = new QueryWrapper();
        queryWrapper.eq("user_account", userAccount);
        queryWrapper.eq("password", encryptPassword(password));
        User user = this.getOne(queryWrapper);
        if (user == null) {
            throw new BusinessException(ErrorCode.BAD_PARAM_ERROR, "账号或密码错误");
        }

        // 3. 记录登录态
        if (request != null) {
            request.getSession().setAttribute(UserConstant.USER_LOGIN_STATE_KEY, user.getId());
        }
        return user;
    }

    private String encryptPassword(String password) {
        final String salt = "dingzi";
        return DigestUtils.md5DigestAsHex((salt + password).getBytes());
    }

    @Override
    public User getLoginUser(HttpServletRequest request) {
        // 1. 获取 session
        HttpSession session = request.getSession();
        // 2. 获取 session 中的用户
        Object userObj = session.getAttribute(UserConstant.USER_LOGIN_STATE_KEY);
        if (userObj == null) {
            throw new BusinessException(ErrorCode.NOT_LOGIN_ERROR);
        }
        Long userId = (Long) userObj;
        // 3. 查询数据库
        User loginUser = this.getById(userId);
        if (loginUser == null) {
            throw new BusinessException(ErrorCode.OPERATION_ERROR);
        }
        return loginUser;
    }

    @Override
    public void userLogout(HttpServletRequest request) {
        // 1. 获取 session
        HttpSession session = request.getSession();
        // 2. 获取 session 中的用户
        Object userObj = session.getAttribute(UserConstant.USER_LOGIN_STATE_KEY);
        if (userObj == null) {
            throw new BusinessException(ErrorCode.NOT_LOGIN_ERROR);
        }
        session.removeAttribute(UserConstant.USER_LOGIN_STATE_KEY);
    }
}
