package com.adem.users.service;

import java.util.List;

import com.adem.users.entities.Role;
import com.adem.users.entities.User;
import com.adem.users.service.register.RegistrationRequest;

public interface UserService {
User saveUser(User user);
User findUserByUsername (String username);
Role addRole(Role role);
User addRoleToUser(String username, String rolename);
List<User> findAllUsers();
User registerUser(RegistrationRequest request);

public void sendEmailUser(User u,String code);

public User validateToken(String code);

}