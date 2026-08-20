package com.fooddelivery.dao;

import java.util.List;
import com.fooddelivery.model.User;

public interface UserDAO {

    int addUser(User user);

    User getUser(int userId);

    List<User> getAllUsers();

    int updateUser(User user);

    int deleteUser(int userId);
    
    User getUserByEmailAndPassword(String email,String password);
}