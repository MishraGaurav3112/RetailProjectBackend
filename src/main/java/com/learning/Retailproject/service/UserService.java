package com.learning.Retailproject.service;

import com.learning.Retailproject.io.UserRequest;
import com.learning.Retailproject.io.UserResponse;

import java.util.List;

public interface UserService {

   UserResponse createUser(UserRequest request);

   String getUSerRole(String email);

   List<UserResponse> readUsers();

   void deleteUser(String id);
}
