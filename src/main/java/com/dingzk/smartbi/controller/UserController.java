package com.dingzk.smartbi.controller;

import com.dingzk.smartbi.common.BaseResponse;
import com.dingzk.smartbi.common.ErrorCode;
import com.dingzk.smartbi.exception.BusinessException;
import com.dingzk.smartbi.model.dto.user.UserLoginRequest;
import com.dingzk.smartbi.model.dto.user.UserRegisterRequest;
import com.dingzk.smartbi.model.entity.User;
import com.dingzk.smartbi.model.vo.LoginUserVo;
import com.dingzk.smartbi.service.UserService;
import com.dingzk.smartbi.utils.RespUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@Tag(name = "用户功能")
public class UserController {

    @Resource
    private UserService userService;

    @PostMapping("/register")
    @Operation(summary = "用户注册")
    BaseResponse<Long> userRegister(@RequestBody UserRegisterRequest userRegisterRequest) {
        if (userRegisterRequest == null) {
            throw new BusinessException(ErrorCode.BAD_PARAM_ERROR);
        }
        String userAccount = userRegisterRequest.getUserAccount();
        String password = userRegisterRequest.getPassword();
        String checkedPassword = userRegisterRequest.getCheckedPassword();
        long userId = userService.userRegister(userAccount, password, checkedPassword);
        return RespUtils.success(userId);
    }

    @PostMapping("/login")
    @Operation(summary = "用户登录")
    BaseResponse<LoginUserVo> userLogin(@RequestBody UserLoginRequest userLoginRequest, HttpServletRequest request) {
        if (userLoginRequest == null) {
            throw new BusinessException(ErrorCode.BAD_PARAM_ERROR);
        }
        String userAccount = userLoginRequest.getUserAccount();
        String password = userLoginRequest.getPassword();
        User loginUser = userService.userLogin(userAccount, password, request);
        return RespUtils.success(LoginUserVo.fromUser(loginUser));
    }

    @GetMapping("/current")
    @Operation(summary = "当前登录用户")
    BaseResponse<LoginUserVo> getCurrentUser(HttpServletRequest request) {
        User loginUser = userService.getLoginUser(request);
        return RespUtils.success(LoginUserVo.fromUser(loginUser));
    }

    @PostMapping("/logout")
    @Operation(summary = "用户登出")
    BaseResponse<Void> userLogout(HttpServletRequest request) {
        userService.userLogout(request);
        return RespUtils.success(null);
    }
}
