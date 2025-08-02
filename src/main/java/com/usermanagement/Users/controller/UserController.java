package com.usermanagement.Users.controller;

import com.usermanagement.Users.model.User;
import com.usermanagement.Users.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usersmanage")
public class UserController {
    @Autowired
    private UserRepository userRepository;
    @PostMapping
    public void addUser(@RequestBody User user){
        userRepository.addNewUser(user);
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable int id){
        return userRepository.getUserById(id);
    }

    @GetMapping("/username/{username}")
    public User getUserByUsername(@PathVariable String username){
        return userRepository.getUserByUsername(username);
    }

    @PutMapping
    public void updateUser(@RequestBody User user){
        userRepository.updateUser(user);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable int id){
        userRepository.deleteUser(id);
    }

    @GetMapping
    public List<User> getAllUsers(){
        return userRepository.getAllUsers();
    }

    @PostMapping("/login")
    public User login (@RequestBody User user){
        return userRepository.login(user.getUsername(), user.getPassword());
    }
}
