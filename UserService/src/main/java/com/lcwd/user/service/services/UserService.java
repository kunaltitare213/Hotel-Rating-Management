package com.lcwd.user.service.services;

import com.lcwd.user.service.entities.User;

import java.util.List;

public interface UserService {
    //user operations

    //create
    User saveUser(User user);

    //Update
    User updateUser(String userId, User user);

    //get all user
    List<User> getAllUser();


    //get user by id
    User getUser(String userId);

    //delete
    void deleteUserById(String userId);

    //TODO: delete
    //TODO: update


}
