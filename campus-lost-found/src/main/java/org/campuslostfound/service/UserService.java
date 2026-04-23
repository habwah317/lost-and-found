package org.campuslostfound.service;

import org.campuslostfound.pojo.User;

public interface UserService {
    User login(String phone, String password);
    User getById(Integer id);
}