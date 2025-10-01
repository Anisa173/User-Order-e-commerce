package com.ecommmerce.demoApp.service;

import com.ecommmerce.demoApp.dto.UserRequest;
import com.ecommmerce.demoApp.dto.UserResponse;
import com.ecommmerce.demoApp.model.User;

import java.util.List;

public interface UserService {

    public List<UserResponse> getAllUsers();
    //public List<User> addNewOne(User user);
    public UserResponse addNewOne(UserRequest userR);


    public UserResponse getUSERById(Integer userId);

    public boolean modifyUser(UserResponse user, Integer userId);


    boolean modifyUser(User user, Integer userId);
}
