package com.stu.helloserver.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.stu.helloserver.common.Result;
import com.stu.helloserver.dto.UserDTO;
import com.stu.helloserver.entity.User;
import com.stu.helloserver.mapper.UserMapper;
import com.stu.helloserver.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    // 原有的 register、login、getUserById 方法实现（此处省略，保留你现有的代码）

    @Override
    public Result<String> register(UserDTO userDTO) {
        // 你的原有实现
        return null;
    }

    @Override
    public Result<String> login(UserDTO userDTO) {
        // 你的原有实现
        return null;
    }

    @Override
    public Result<String> getUserById(Long id) {
        // 你的原有实现
        return null;
    }

    // 新增：分页查询实现
    @Override
    public Result<IPage<User>> getUserPage(Integer pageNum, Integer pageSize) {
        // 1. 创建分页对象（当前页码，每页条数）
        Page<User> pageParam = new Page<>(pageNum, pageSize);
        // 2. 执行分页查询（第二个参数为查询条件，null 表示查询全部）
        IPage<User> userPage = userMapper.selectPage(pageParam, null);
        // 3. 返回结果（IPage 中已包含 records、total、current、pages 等）
        return Result.success(userPage);
    }
}