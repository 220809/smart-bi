package com.dingzk.smartbi.controller;

import com.dingzk.smartbi.common.BaseResponse;
import com.dingzk.smartbi.exception.BusinessException;
import com.dingzk.smartbi.model.dto.user.UserRegisterRequest;
import com.dingzk.smartbi.service.UserService;
import com.dingzk.smartbi.utils.RespUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.dingzk.smartbi.common.ErrorCode;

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
}
