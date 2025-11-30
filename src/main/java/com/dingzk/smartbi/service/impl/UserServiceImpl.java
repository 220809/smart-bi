package com.dingzk.smartbi.service.impl;

import com.dingzk.smartbi.service.UserService;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.dingzk.smartbi.model.entity.User;
import com.dingzk.smartbi.mapper.UserMapper;
import org.springframework.stereotype.Service;

/**
 *  服务层实现。
 *
 * @author dingzk
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User>  implements UserService {

}
