package com.stu.helloserver.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.stu.helloserver.common.Result;
import com.stu.helloserver.dto.UserDTO;
import com.stu.helloserver.entity.User;  // 假设你有一个 User 实体类对应 sys_user 表

public interface UserService {
    Result<String> register(UserDTO userDTO);
    Result<String> login(UserDTO userDTO);
    Result<String> getUserById(Long id);

    // 新增：分页查询用户列表
    Result<IPage<User>> getUserPage(Integer pageNum, Integer pageSize);
}