package com.eventManagement.eventMngmt.service;


import com.eventManagement.eventMngmt.model.User;
import com.eventManagement.eventMngmt.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    //autowiring with constructor
    private UserRepository userRepository;
    UserService(UserRepository userRepository){
        this.userRepository=userRepository;
    }

    public List<User> getUsers() {
        return userRepository.findAll();
    }
    public User getUserById(int id) {
        return userRepository.findById(id).orElse(null);
    }
    public void addUsers(User user) {
        userRepository.save(user);
    }

    public User updateUser(int id, User user) {
        User curr=getUserById(id);
        if(curr!=null){
            curr.setEmail(user.getEmail());
            curr.setName(user.getName());
            curr.setPassword(user.getPassword());
            curr.setPhoneNumber(user.getPhoneNumber());
            curr.setRole(user.getRole());
        }
            return curr;
    }


    public void deleteUser(int id) {
        userRepository.deleteById(id);
    }
}
