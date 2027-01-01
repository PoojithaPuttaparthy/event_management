package com.eventManagement.eventMngmt.controller;

import com.eventManagement.eventMngmt.model.User;
import com.eventManagement.eventMngmt.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserController {


    //constructor for autowiring
    private UserService userService;
    UserController(UserService userService){
        this.userService=userService;
    }

    @GetMapping("/users")
    public ResponseEntity<List<User>> getUsers(){
        return new ResponseEntity<>(userService.getUsers(), HttpStatus.OK);
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<User> getUserById(@PathVariable int id){
        User user=userService.getUserById(id);
        if(user==null)
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(user,HttpStatus.OK);
    }
    @PostMapping("/users")
    public void addUsers(@RequestBody User user){
        userService.addUsers(user);
    }

    @PutMapping("/users/{id}")
    public ResponseEntity<User> updateuser(@PathVariable int id,@RequestBody User user){
        return new ResponseEntity<>(userService.updateUser(id,user),HttpStatus.OK);
    }

    @DeleteMapping("/users/{id}")
    public void deleteUser(@PathVariable int id){
        userService.deleteUser(id);
    }
}
