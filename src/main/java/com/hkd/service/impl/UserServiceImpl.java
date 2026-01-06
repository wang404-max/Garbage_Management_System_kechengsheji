package com.hkd.service.impl;

import com.hkd.dao.UserDao;
import com.hkd.domain.User;
import com.hkd.service.UserService;
import com.hkd.util.PasswordUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserDao userDao;
    @Override
    public Boolean addUser(User user) throws Exception {
        return userDao.addUser(user);
    }

    @Override
    public Boolean updateUser(User user) {
        Date now = new Date();
        user.setUpdate_time(now);
        return userDao.updateUser(user);
    }

    @Override
    public Boolean deleteUser(int id) {
        return userDao.deleteUser(id);
    }

    @Override
    public List<User> getall() {
        return userDao.getall();
    }

    @Override
    public User getBuId(int id) {
        return userDao.getUserById(id);
    }

    @Override
    public User getBuName(String username) {
        return userDao.getUserByUsername(username);
    }

    @Override
    public String registerUser(User user) throws Exception {
        if(userDao.getUserByUsername(user.getUsername()) != null){
            throw new Exception("用户名已存在!");
        }
        Date now = new Date();
        user.setCreate_time(now);
        user.setUpdate_time(now);
        String password= PasswordUtil.encryptPassword(user.getPassword());
        user.setPassword(password);
        return userDao.addUser(user)?"注册成功！":"注册失败，请再试一次或联系工作人员！";
    }

    @Override
    public User loginUser(User user) throws Exception {
        User user1 = userDao.getUserByUsername(user.getUsername());
        if(user1==null){
            return null;
        }
        if(PasswordUtil.checkPassword(user.getPassword(),user1.getPassword())){
            return user;
        }else{
            return null;
        }
    }

    @Override
    public Boolean updateUserRoleAndStatus(User user) {
        Date now = new Date();
        user.setUpdate_time(now);
        return userDao.updateUserRoleAndStatus(user);
    }

    @Override
    public Boolean resetUserPassword(int userId, String newPassword) {
        User user = userDao.getUserById(userId);
        if (user == null) {
            return false;
        }
        user.setPassword(PasswordUtil.encryptPassword(newPassword));
        Date now = new Date();
        user.setUpdate_time(now);
        return userDao.updateUserPassword(user);
    }
}
