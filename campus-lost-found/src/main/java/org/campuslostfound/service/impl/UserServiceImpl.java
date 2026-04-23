package org.campuslostfound.service.impl;

import org.campuslostfound.mapper.UserMapper;
import org.campuslostfound.pojo.User;
import org.campuslostfound.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    private final UserMapper userMapper;

    public UserServiceImpl(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    @Override
    public User login(String phone, String password) {
        return userMapper.login(phone, password);
    }

    @Override
    public User getById(Integer id) {
        return userMapper.selectById(id);
    }
}