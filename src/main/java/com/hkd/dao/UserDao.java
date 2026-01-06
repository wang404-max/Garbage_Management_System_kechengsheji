package com.hkd.dao;

import com.hkd.domain.User;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

public interface UserDao {
    @Insert("insert into user(username,password,role,create_time,update_time)VALUES (#{username},#{password},#{role},#{create_time},#{update_time})")
    public Boolean addUser(User user);
    @Select("select * from user where id=#{id}")
    public User getUserById(int id);
    @Select("select * from user")
    public List<User> getall();
    @Update("update user set username=#{username},password=#{password},update_time=#{update_time} where id=#{id}")
    public Boolean updateUser(User user);
    @Update("update user set role=#{role},status=#{status},update_time=#{update_time} where id=#{id}")
    public Boolean updateUserRoleAndStatus(User user);
    @Update("update user set password=#{password},update_time=#{update_time} where id=#{id}")
    public Boolean updateUserPassword(User user);
    @Delete("delete from user where id=#{id}")
    public Boolean deleteUser(int id);
    @Select("select * from user where username=#{username}")
    public User getUserByUsername(String username);
}
