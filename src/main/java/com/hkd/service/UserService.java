package com.hkd.service;

import com.hkd.domain.User;

import java.util.List;

public interface UserService {
    public Boolean addUser(User user) throws Exception;
    public Boolean updateUser(User user);
    public Boolean deleteUser(int id);
    public List<User> getall();
    public User getBuId(int id);
    public User getBuName(String username);
    public String registerUser(User user) throws Exception;
    public User loginUser(User user) throws Exception;
    public Boolean updateUserRoleAndStatus(User user);
    public Boolean resetUserPassword(int userId, String newPassword);
}
